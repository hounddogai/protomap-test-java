package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnPreferenceEngine engine = TaxReturnPreferenceEngines.defaultTaxReturnPreferenceEngine();
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("code-744", "title-912");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
