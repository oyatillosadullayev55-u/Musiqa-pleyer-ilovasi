import 'dart:math';
import 'package:flutter/material.dart' hide RepeatMode;
import 'package:flutter_test/flutter_test.dart';
import 'package:music_player/models/queue_policy.dart';
import 'package:music_player/models/repeat_mode.dart';
import 'package:music_player/widgets/bottom_panel.dart';

void main() {
  test('queue handles empty, single, wrap and shuffle without repeats', () {
    final rng = Random(12);
    expect(nextIndex(-1, 0, true, rng), -1);
    expect(nextIndex(0, 1, true, rng), 0);
    expect(nextIndex(3, 4, false, rng), 0);
    for (var i = 0; i < 200; i++) {
      final index = nextIndex(i % 5, 5, true, rng);
      expect(index, inInclusiveRange(0, 4));
      expect(index, isNot(i % 5));
    }
  });

  testWidgets('empty player disables seeking but can open the library', (tester) async {
    var taps = 0;
    await tester.pumpWidget(MaterialApp(home: Scaffold(body: SizedBox(
      width: 320,
      child: BottomPanel(
        position: 0, duration: 0, isPlaying: false,
        repeatMode: RepeatMode.off, isShuffle: false, onSeek: (_) {},
        onTogglePlay: () => taps++, onRepeat: () {}, onShuffle: () {},
        onPrevious: () {}, onNext: () {},
      ),
    ))));
    expect(tester.widget<Slider>(find.byType(Slider)).onChanged, isNull);
    await tester.tap(find.byTooltip('Ijro'));
    expect(taps, 1);
  });
}
