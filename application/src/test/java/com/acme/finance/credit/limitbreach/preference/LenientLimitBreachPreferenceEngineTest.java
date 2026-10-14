package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientLimitBreachPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientLimitBreachPreferenceEngine engine = LenientLimitBreachPreferenceEngines.defaultLenientLimitBreachPreferenceEngine();
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("code-946", "label-606");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
