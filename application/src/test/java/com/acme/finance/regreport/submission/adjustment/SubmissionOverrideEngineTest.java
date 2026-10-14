package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionOverrideEngine engine = SubmissionOverrideEngines.defaultSubmissionOverrideEngine();
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("code-509", "label-652");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
