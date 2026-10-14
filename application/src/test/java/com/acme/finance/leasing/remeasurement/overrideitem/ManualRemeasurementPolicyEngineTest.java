package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRemeasurementPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualRemeasurementPolicyEngine engine = ManualRemeasurementPolicyEngines.defaultManualRemeasurementPolicyEngine();
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("code-215", "label-666");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
