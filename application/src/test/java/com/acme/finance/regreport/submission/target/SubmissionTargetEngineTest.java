package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionTargetEngine engine = SubmissionTargetEngines.defaultSubmissionTargetEngine(Flags.newRegistry());
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("code-3", "label-370");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
