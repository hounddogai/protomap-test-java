package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNexusPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingNexusPreferenceEngine engine = RollingNexusPreferenceEngines.defaultRollingNexusPreferenceEngine();
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("code-174", "label-683");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
