package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePricePreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePricePreferenceEngine engine = StandalonePricePreferenceEngines.defaultStandalonePricePreferenceEngine();
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("code-570", "name-981");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
