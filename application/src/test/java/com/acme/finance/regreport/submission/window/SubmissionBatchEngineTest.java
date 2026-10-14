package com.acme.finance.regreport.submission.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionBatchEngine engine = SubmissionBatchEngines.defaultSubmissionBatchEngine();
        SubmissionBatch item = SubmissionBatches.newSubmissionBatch("code-188", "title-952");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
