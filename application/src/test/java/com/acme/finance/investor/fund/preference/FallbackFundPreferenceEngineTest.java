package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackFundPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackFundPreferenceEngine engine = FallbackFundPreferenceEngines.defaultFallbackFundPreferenceEngine();
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("code-880", "label-570");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
