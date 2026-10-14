package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSubmissionCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedSubmissionCycleEngine engine = WeightedSubmissionCycleEngines.defaultWeightedSubmissionCycleEngine();
        WeightedSubmissionCycle item = WeightedSubmissionCycles.newWeightedSubmissionCycle("code-957", "title-279");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
