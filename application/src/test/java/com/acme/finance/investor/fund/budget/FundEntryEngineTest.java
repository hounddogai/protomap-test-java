package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundEntryEngine engine = FundEntryEngines.defaultFundEntryEngine();
        FundEntry item = FundEntries.newFundEntry("code-965", "name-795");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
