package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionCheckpointEngine engine = SubmissionCheckpointEngines.defaultSubmissionCheckpointEngine(Flags.newRegistry());
        SubmissionCheckpoint item = SubmissionCheckpoints.newSubmissionCheckpoint("code-249", "title-764");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
