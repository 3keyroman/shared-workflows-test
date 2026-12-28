import assert from "node:assert/strict";
import { test } from "node:test";

import { clamp } from "../src/clamp.ts";

test("keeps a value between the bounds", () => {
  assert.equal(clamp(5, 1, 9), 5);
});

test("returns the nearer bound", () => {
  assert.equal(clamp(0, 1, 9), 1);
  assert.equal(clamp(10, 1, 9), 9);
});
