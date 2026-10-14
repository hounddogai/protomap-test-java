package com.acme.finance.cashmgmt.cashposition.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionPreferenceEngine engine = CashPositionPreferenceEngines.defaultCashPositionPreferenceEngine();
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("code-869", "label-816");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
