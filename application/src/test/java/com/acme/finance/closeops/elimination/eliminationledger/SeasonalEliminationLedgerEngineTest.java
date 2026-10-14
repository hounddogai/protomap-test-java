package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalEliminationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalEliminationLedgerEngine engine = SeasonalEliminationLedgerEngines.defaultSeasonalEliminationLedgerEngine();
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("code-452", "name-994");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
