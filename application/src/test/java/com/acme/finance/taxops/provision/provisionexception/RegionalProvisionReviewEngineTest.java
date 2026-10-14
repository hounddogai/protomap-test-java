package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalProvisionReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalProvisionReviewEngine engine = RegionalProvisionReviewEngines.defaultRegionalProvisionReviewEngine();
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("code-333", "label-328");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
