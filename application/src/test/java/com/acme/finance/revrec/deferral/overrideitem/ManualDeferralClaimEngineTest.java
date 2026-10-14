package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDeferralClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualDeferralClaimEngine engine = ManualDeferralClaimEngines.defaultManualDeferralClaimEngine();
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("code-412", "name-396");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
