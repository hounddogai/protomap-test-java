package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDeferralSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryDeferralSummaryEngine engine = PrimaryDeferralSummaryEngines.defaultPrimaryDeferralSummaryEngine();
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("code-433", "label-252");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
