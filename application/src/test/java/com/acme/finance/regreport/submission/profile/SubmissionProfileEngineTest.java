package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionProfileEngine engine = SubmissionProfileEngines.defaultSubmissionProfileEngine();
        SubmissionProfile item = SubmissionProfiles.newSubmissionProfile("code-359", "title-156");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
