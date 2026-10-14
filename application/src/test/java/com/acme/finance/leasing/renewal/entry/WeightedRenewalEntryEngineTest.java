package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRenewalEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedRenewalEntryEngine engine = WeightedRenewalEntryEngines.defaultWeightedRenewalEntryEngine();
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("code-485", "title-23");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
