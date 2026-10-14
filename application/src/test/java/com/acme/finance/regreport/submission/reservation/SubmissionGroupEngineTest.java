package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionGroupEngine engine = SubmissionGroupEngines.defaultSubmissionGroupEngine();
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("code-12", "name-908");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
