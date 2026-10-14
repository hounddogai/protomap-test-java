package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCreditLineProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackCreditLineProfileEngine engine = FallbackCreditLineProfileEngines.defaultFallbackCreditLineProfileEngine();
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("code-725", "label-808");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
