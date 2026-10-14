package com.acme.finance.regreport.submission.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionRequestEngine engine = SubmissionRequestEngines.defaultSubmissionRequestEngine(Flags.newRegistry());
        SubmissionRequest item = SubmissionRequests.newSubmissionRequest("code-578", "title-633");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
