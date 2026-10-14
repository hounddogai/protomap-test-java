package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientCapitalCallLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientCapitalCallLedgerEngine engine = LenientCapitalCallLedgerEngines.defaultLenientCapitalCallLedgerEngine(Flags.newRegistry());
        LenientCapitalCallLedger item = LenientCapitalCallLedgers.newLenientCapitalCallLedger("code-864", "name-198");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
