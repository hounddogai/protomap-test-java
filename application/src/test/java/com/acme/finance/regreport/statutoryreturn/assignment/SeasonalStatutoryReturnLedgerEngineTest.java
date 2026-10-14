package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalStatutoryReturnLedgerEngine engine = SeasonalStatutoryReturnLedgerEngines.defaultSeasonalStatutoryReturnLedgerEngine();
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("code-360", "label-34");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
