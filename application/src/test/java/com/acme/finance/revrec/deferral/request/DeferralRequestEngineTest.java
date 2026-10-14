package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralRequestEngine engine = DeferralRequestEngines.defaultDeferralRequestEngine();
        DeferralRequest item = DeferralRequests.newDeferralRequest("code-555", "label-524");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
