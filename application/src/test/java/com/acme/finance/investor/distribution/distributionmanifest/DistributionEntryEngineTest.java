package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionEntryEngine engine = DistributionEntryEngines.defaultDistributionEntryEngine();
        DistributionEntry item = DistributionEntries.newDistributionEntry("code-200", "title-964");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
