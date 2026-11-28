package org.varienaja.adventofcode2026;

import static org.junit.Assert.assertEquals;

import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;

import org.junit.Test;
import org.varienaja.PuzzleAbs;

/**
 * Solutions for Advent of Code 2026. Day 0 is a warming-up exercise from Soultaker.
 *
 * @author Varienaja
 * @see <a href="https://adventofcode.com/2026">adventofcode.com</a>
 */
public class Puzzle00 extends PuzzleAbs {

  @Test
  public void doA() {
    announceResultA();
    String result = solve(getLongInput());
    System.out.println(result);
    assertEquals(
        "ZIEGINDSKOMTDESTOOMBOOTUITSPANJEWEERAANHIJBRENGTONSSINTNICOLAASIKZIEHEMALSTAANHOEHUPPELTZIJNPAARDJEHETDEKOPENNEERHOEWAAIENDEWIMPELSALHEENENALWEERPIETSTAATTELACHENENROEPTONSALTOEWIEZOETISKRIJGTLEKKERSWIESTOUTISDEROEOLIEVESINTNICOLAASKOMOOKEENSBIJMIJENRIJDTOCHNIETSTILLETJESONSHUISJEVOORBIJZIEGINDSKOMTDESTOOMBOOTUITSPANJEWEERAANHIJBRENGTONSSINTNICOLAASIKZIEHEMALSTAANHOEHUPPELTZIJNPAARDJEHETDEKOPENNEERHOEWAAIENDEWIMPELSALHEENENALWEERPIETSTAATTELACHENENROEPTONSALTOEWIEZOETISKRIJGTLEKKERSWIESTOUTISDEROEOLIEVESINTNICOLAASKOMOOKEENSBIJMIJENRIJDTOCHNIETSTILLETJESONSHUISJEVOORBIJSINTERKLAASISJARIGIKZETMIJNSCHOENVASTKLAARWELLICHTDATHIJHEMVOLDOETMETJAWISTIKHETMAAROOKLEGIKWATHAVERENWATHOOIVOORTPAARDWANTDATTROUWEBEESTJEISDATHEUSWELWAARDALSDEKLEINTJESSLAPENKOMTDEGOEDESINTDIEVANALLEKINDERENONSHETMEESTBEMINTHETPAARDJEZWAARBELADENTREKTHIJMETZICHVOORTENPIETDIEVERTELTHEMWATHIJHEEFTGEHOORDSINTERKLAASISJARIGIKZETMIJNSCHOENVASTKLAARWELLICHTDATHIJHEMVOLDOETMETJAWISTIKHETMAAROOKLEGIKWATHAVERENWATHOOIVOORTPAARDWANTDATTROUWEBEESTJEISDATHEUSWELWAARDZIEDEMAANSCHIJNTDOORDEBOMENMAKKERSSTAAKTUWWILDGERAASTHEERLIJKAVONDJEISGEKOMENTAVONDJEVANSINTERKLAASVOLVERWACHTINGKLOPTONSHARTSINTHEEFTPAKJESMEEGEBRACHTVOLVERWACHTINGKLOPTONSHARTSINTHEEFTPAKJESMEEGEBRACHT",
        result);
  }

  @Test
  public void testA() {
    assertEquals("DBCI", solve(List.of(3L, -2L, 0L, 4L)));
  }

  @Test
  public void testB() {
    assertEquals("ZIEGINDSKOMTDESTOOMBOOTUITSPANJE", solve(getLongTestInput()));
  }

  private String solve(List<Long> lines) {
    NavigableSet<Long> taken = new TreeSet<>();
    StringBuilder result = new StringBuilder();

    long ix = 0;
    for (long step : lines) {
      long d = step >= 0 ? 1 : -1;
      long start = ix + (step <= 0 ? d : 0); // start at ix-1 for negative steps
      long destination = ix + step;

      long compensation = 0;
      int jump;
      while ((jump = taken.subSet(Math.min(start, destination), true, Math.max(start, destination), true).size()) > 0) {
        long extension = d * jump;
        compensation += extension; // compensate taken letters
        start = destination + d;
        destination += extension;
      }

      ix += step + compensation;
      taken.add(ix);
      result.append((char)('A' + ix % 26));
    }
    return result.toString();
  }

}
