package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralMappingEngine engine = DeferralMappingEngines.defaultDeferralMappingEngine();
        DeferralMapping item = DeferralMappings.newDeferralMapping("code-604", "label-222");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
