package org.varienaja.adventofcode2026;

import static org.junit.Assert.assertEquals;

import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;
import java.util.NavigableMap;
import java.util.TreeMap;

import org.junit.Test;
import org.varienaja.PuzzleAbs;

/**
 * Solutions for Advent of Code 2026.
 *
 * @author Varienaja
 * @see <a href="https://adventofcode.com/2026">adventofcode.com</a>
 */
public class Puzzle01 extends PuzzleAbs {

  @Test
  public void doA() {
    announceResultA();
    long result = solve(getLongInput(), true);
    System.out.println(result);
    assertEquals(228101132L, result);
  }

  @Test
  public void doB() {
    announceResultB();
    long result = solve(getLongInput(), false);
    System.out.println(result);
    assertEquals(82294380L, result);
  }

  @Test
  public void testA() {
    assertEquals(186276L, solve(getLongTestInput(), true));
  }

  @Test
  public void testB() {
    assertEquals(193050L, solve(getLongTestInput(), false));
  }

  private long solve(List<Long> lines, boolean descending) {
    NavigableMap<Long, Long> nr2frequency = new TreeMap<>();
    lines.stream().forEach(step -> nr2frequency.compute(step, (k, v) -> v == null ? 1 : v + 1));

    // Sort by value
    List<Entry<Long, Long>> entries = new LinkedList<>(nr2frequency.entrySet());
    Collections.sort(entries, Comparator.comparingLong(Entry::getValue));
    if (descending) {
      Collections.reverse(entries);
    }

    // Take top 3
    return entries.subList(0, 3).stream().mapToLong(Entry::getKey).reduce((a, b) -> a * b).orElse(0L);
  }

}
