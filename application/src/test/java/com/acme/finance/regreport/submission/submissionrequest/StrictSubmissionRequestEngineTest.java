package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictSubmissionRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictSubmissionRequestEngine engine = StrictSubmissionRequestEngines.defaultStrictSubmissionRequestEngine(Flags.newRegistry());
        StrictSubmissionRequest item = StrictSubmissionRequests.newStrictSubmissionRequest("code-219", "name-921");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
