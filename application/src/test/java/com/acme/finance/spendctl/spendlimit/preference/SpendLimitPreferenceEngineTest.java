package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitPreferenceEngine engine = SpendLimitPreferenceEngines.defaultSpendLimitPreferenceEngine();
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("code-608", "title-3");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
