/** Returns the value, or the nearer bound when it is outside of them. */
export function clamp(value: number, low: number, high: number): number {
  if (value < low) {
    return low;
  }
  return value > high ? high : value;
}
