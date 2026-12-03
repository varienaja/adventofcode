package org.varienaja.adventofcode2026;

import static org.junit.Assert.assertEquals;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.SequencedCollection;
import java.util.stream.Collectors;

import org.junit.Test;
import org.varienaja.Point;
import org.varienaja.PuzzleAbs;

/**
 * Solutions for Advent of Code 2026.
 *
 * @author Varienaja
 * @see <a href="https://adventofcode.com/2026">adventofcode.com</a>
 */
public class Puzzle03 extends PuzzleAbs {

  @Test
  public void doA() {
    announceResultA();
    long result = countSquares(getTrees(getInput()), false);
    System.out.println(result);
    assertEquals(316L, result);
  }

  @Test
  public void doB() {
    announceResultB();
    long result = countSquares(getTrees(getInput()), true);
    System.out.println(result);
    assertEquals(1273L, result);
  }

  @Test
  public void testA() {
    assertEquals(2, countSquares(getTrees(List.of( //
        "#..#", //
        ".##.", //
        ".##.", //
        "#..#")), false));

    assertEquals(5, countSquares(getTrees(List.of( //
        "#.#.#", //
        ".....", //
        "#.#.#", //
        ".....", //
        "#.#.#")), false));

    assertEquals(30, countSquares(getTrees(List.of( //
        "#####", //
        "#####", //
        "#####", //
        "#####", //
        "#####")), false));
  }

  @Test
  public void testB() {
    assertEquals(1, countSquares(getTrees(List.of( //
        ".#...", //
        "....#", //
        ".....", //
        "#....", //
        "...#.")), true));

    assertEquals(196, countSquares(getTrees(List.of( //
        "#######", //
        "#######", //
        "#######", //
        "#######", //
        "#######", //
        "#######", //
        "#######")), true));
  }

  private long countSquares(SequencedCollection<Point> trees, boolean allowRotate) {
    long result = 0L;

    Iterator<Point> it = trees.iterator();
    while (it.hasNext()) {
      Point p = it.next();
      // Because trees are ordered left-to-right, top-to-buttom, we can remove 'p' so we
      // don't make too many comparisons and we don't count the same square multiple times.
      it.remove();
      for (Point candidate : trees) {
        int dX = candidate.x - p.x;
        int dY = candidate.y - p.y;
        if (allowRotate || dY == 0) {
          if (trees.contains(new Point(p.x - dY, p.y + dX)) && //
              trees.contains(new Point(candidate.x - dY, candidate.y + dX))) {
            ++result;
          }
        }
      }
    }

    return result;
  }

  private SequencedCollection<Point> getTrees(List<String> lines) {
    return super.parseWorld(lines).entrySet().stream() //
        .filter(e -> e.getValue() == '#') // We only need trees
        .map(Entry::getKey) //
        .collect(Collectors.toCollection(LinkedHashSet::new));
  }

}
