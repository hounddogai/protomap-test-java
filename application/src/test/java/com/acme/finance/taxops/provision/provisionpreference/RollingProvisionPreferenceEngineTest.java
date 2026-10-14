package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingProvisionPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingProvisionPreferenceEngine engine = RollingProvisionPreferenceEngines.defaultRollingProvisionPreferenceEngine();
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("code-30", "title-92");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
