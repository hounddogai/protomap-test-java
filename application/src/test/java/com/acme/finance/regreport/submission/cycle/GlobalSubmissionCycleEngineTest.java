package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSubmissionCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalSubmissionCycleEngine engine = GlobalSubmissionCycleEngines.defaultGlobalSubmissionCycleEngine();
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("code-868", "label-681");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
