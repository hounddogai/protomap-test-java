package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingTierEngine engine = FilingTierEngines.defaultFilingTierEngine();
        FilingTier item = FilingTiers.newFilingTier("code-435", "name-369");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
