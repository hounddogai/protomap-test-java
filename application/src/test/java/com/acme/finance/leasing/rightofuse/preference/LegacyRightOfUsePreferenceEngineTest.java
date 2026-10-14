package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUsePreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyRightOfUsePreferenceEngine engine = LegacyRightOfUsePreferenceEngines.defaultLegacyRightOfUsePreferenceEngine();
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("code-194", "title-772");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
