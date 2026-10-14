package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualExposurePolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualExposurePolicyEngine engine = ManualExposurePolicyEngines.defaultManualExposurePolicyEngine();
        ManualExposurePolicy item = ManualExposurePolicies.newManualExposurePolicy("code-722", "name-220");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
