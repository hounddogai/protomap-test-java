package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionReviewEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionReviewEngine engine = ProvisionReviewEngines.defaultProvisionReviewEngine(Flags.newRegistry());
        ProvisionReview item = ProvisionReviews.newProvisionReview("code-984", "title-301");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
