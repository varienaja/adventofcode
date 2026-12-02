package org.varienaja.adventofcode2026;

import static org.junit.Assert.assertEquals;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.junit.Test;
import org.varienaja.PuzzleAbs;

/**
 * Solutions for Advent of Code 2026.
 *
 * @author Varienaja
 * @see <a href="https://adventofcode.com/2026">adventofcode.com</a>
 */
public class Puzzle02 extends PuzzleAbs {
  private static final String COLOURS = "roygbv";

  @Test
  public void doA() {
    announceResultA();
    long result = solve(getInputString());
    System.out.println(result);
    assertEquals(3228L, result);
  }

  @Test
  public void doB() {
    announceResultB();
    long result = solve(rearrange(getInputString()));
    System.out.println(result);
    assertEquals(5443L, result);
  }

  @Test
  public void testA() {
    assertEquals(16L, solve("obbvb"));
    assertEquals(11L, solve("roygbv"));
    assertEquals(30L, solve("vbgyor"));
    assertEquals(35L, solve("vvvvvv"));
  }

  @Test
  public void testB() {
    assertEquals("rvvvbg", rearrange("vrvbvg"));
    assertEquals(33L, solve(rearrange("vrvbvg")));
    assertEquals(32L, solve(rearrange("rybryb")));
    assertEquals(55L, solve(rearrange("groovyyoyo")));
    assertEquals(103L, solve(rearrange("roygbvroygbvroygbv")));
  }

  private String rearrange(String program) {
    String sortOrder = "rvbgyo"; // COLOURS.substring(1) + COLOURS.charAt(0); reversed
    Map<Character, Integer> c2freq = new TreeMap<>(Comparator.comparingInt(sortOrder::indexOf));
    program.chars().mapToObj(i -> (char)i).forEach(c -> c2freq.compute(c, (k, v) -> v == null ? 1 : v + 1));
    return c2freq.entrySet().stream().map(e -> ("" + e.getKey()).repeat(e.getValue())).collect(Collectors.joining());
  }

  private long solve(String program) {
    long distance = 0L;
    int ix = 0; // We start at the first letter of COLOURS
    for (char c : program.toCharArray()) {
      int currentIx = ix;
      int targetIx = COLOURS.indexOf(c);
      distance += targetIx <= ix ? targetIx + COLOURS.length() - currentIx : targetIx - currentIx;
      ix = targetIx;
    }

    return distance;
  }

}
