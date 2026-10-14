package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionThresholdEngine engine = SubmissionThresholdEngines.defaultSubmissionThresholdEngine(Flags.newRegistry());
        SubmissionThreshold item = SubmissionThresholds.newSubmissionThreshold("code-554", "label-52");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
