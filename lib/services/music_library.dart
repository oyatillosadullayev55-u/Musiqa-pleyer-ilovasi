import 'dart:io';
import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';
import 'package:permission_handler/permission_handler.dart';
import '../models/song.dart';

class MusicLibrary extends ChangeNotifier {
  static const channel = MethodChannel('music/library');
  List<Song> songs = const [];
  bool loading = false;
  bool permissionDenied = false;
  bool failed = false;
  bool _closed = false;

  Future<void> load() async {
    if (loading || _closed) return;
    loading = true;
    permissionDenied = failed = false;
    notifyListeners();
    try {
      if (!Platform.isAndroid) {
        failed = true;
        return;
      }
      final sdk = await channel.invokeMethod<int>('sdk');
      final permission = (sdk ?? 0) >= 33 ? Permission.audio : Permission.storage;
      if (_closed) return;
      if (!(await permission.request()).isGranted) {
        permissionDenied = true;
        songs = const [];
        return;
      }
      if (_closed) return;
      final rows = await channel.invokeListMethod<dynamic>('songs');
      songs = [
        for (final row in rows ?? const [])
          if (row is Map && row['path'] is String && row['title'] is String)
            Song(path: row['path'] as String, title: row['title'] as String,
              folder: row['folder'] as String? ?? 'Telefon'),
      ];
    } on Exception {
      failed = true;
    } finally {
      loading = false;
      if (!_closed) notifyListeners();
    }
  }

  @override
  void dispose() {
    _closed = true;
    super.dispose();
  }
}
