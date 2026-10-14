package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingTemplatePolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingTemplatePolicyEngine engine = RollingTemplatePolicyEngines.defaultRollingTemplatePolicyEngine(Flags.newRegistry());
        RollingTemplatePolicy item = RollingTemplatePolicies.newRollingTemplatePolicy("code-434", "label-915");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
