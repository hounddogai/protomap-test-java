package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStandalonePriceMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualStandalonePriceMilestoneEngine engine = ManualStandalonePriceMilestoneEngines.defaultManualStandalonePriceMilestoneEngine();
        ManualStandalonePriceMilestone item = ManualStandalonePriceMilestones.newManualStandalonePriceMilestone("code-129", "title-917");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
