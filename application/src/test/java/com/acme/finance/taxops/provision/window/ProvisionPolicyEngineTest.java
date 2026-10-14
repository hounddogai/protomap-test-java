package com.acme.finance.taxops.provision.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionPolicyEngine engine = ProvisionPolicyEngines.defaultProvisionPolicyEngine();
        ProvisionPolicy item = ProvisionPolicies.newProvisionPolicy("code-134", "title-531");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
