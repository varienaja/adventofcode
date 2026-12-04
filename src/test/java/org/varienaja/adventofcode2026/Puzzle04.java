package org.varienaja.adventofcode2026;

import static org.junit.Assert.assertEquals;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.Test;
import org.varienaja.PuzzleAbs;

/**
 * Solutions for Advent of Code 2026.
 *
 * @author Varienaja
 * @see <a href="https://adventofcode.com/2026">adventofcode.com</a>
 */
public class Puzzle04 extends PuzzleAbs {

  @Test
  public void doA() {
    announceResultA();
    long result = solve(getInput());
    System.out.println(result);
    assertEquals(7968L, result);
  }

  @Test
  public void doB() {
    announceResultB();
    long result = minimalInstructions(getInput().stream().collect(Collectors.joining()));
    System.out.println(result);
    assertEquals(1978L, result);
  }

  @Test
  public void testA() {
    assertEquals(16, solve(getTestInput()));
  }

  @Test
  public void testB() {
    assertEquals(16, minimalInstructions("rro???g?g?????r???????g???yy?v?o???vb?g???y??v?or????r?o????????r??v?r"));
  }

  private long minimalInstructions(String barcode) {
    return IntStream.rangeClosed(1, barcode.length()) //
        .parallel() // speedup part B
        .filter(len -> testParts(barcode, len)) //
        .findFirst() //
        .orElseThrow(() -> new IllegalStateException("No solution found for barcode: " + barcode));
  }

  private long solve(List<String> input) {
    return input.stream().mapToLong(this::minimalInstructions).sum();
  }

  private boolean testParts(String barcode, int len) {
    // Test if the parts are all the same, ignoring '?'
    for (int i = 0; i < len; i++) {
      char column = '?'; // if all characters in this column are '?', we're happy
      for (int ix = i; ix < barcode.length(); ix += len) {
        char c = barcode.charAt(ix);
        if (c != '?') {
          if (column == '?') {
            column = c; // the '?' may be overwritten by some character
          } else if (column != c) {
            return false; // there is another character in this column; we cannot continue
          }
        }
      }
    }
    return true;
  }
}
