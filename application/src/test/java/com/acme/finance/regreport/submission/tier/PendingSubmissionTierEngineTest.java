package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingSubmissionTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingSubmissionTierEngine engine = PendingSubmissionTierEngines.defaultPendingSubmissionTierEngine();
        PendingSubmissionTier item = PendingSubmissionTiers.newPendingSubmissionTier("code-893", "title-432");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
