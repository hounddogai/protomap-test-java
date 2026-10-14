package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeasePreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeasePreferenceEngine engine = LeasePreferenceEngines.defaultLeasePreferenceEngine();
        LeasePreference item = LeasePreferences.newLeasePreference("code-14", "label-967");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
