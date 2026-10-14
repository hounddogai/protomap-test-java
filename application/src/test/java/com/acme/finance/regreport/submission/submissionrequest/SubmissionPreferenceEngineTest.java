package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionPreferenceEngine engine = SubmissionPreferenceEngines.defaultSubmissionPreferenceEngine();
        SubmissionPreference item = SubmissionPreferences.newSubmissionPreference("code-212", "name-151");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
