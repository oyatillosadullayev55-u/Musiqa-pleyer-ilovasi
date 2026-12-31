import 'dart:math';

int nextIndex(int current, int length, bool shuffle, Random random) {
  if (length <= 0) return -1;
  if (current < 0 || current >= length) return 0;
  if (!shuffle || length == 1) return (current + 1) % length;
  return (current + 1 + random.nextInt(length - 1)) % length;
}
