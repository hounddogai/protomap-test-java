package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingValidationPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingValidationPolicyEngine engine = RollingValidationPolicyEngines.defaultRollingValidationPolicyEngine();
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("code-314", "label-897");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
