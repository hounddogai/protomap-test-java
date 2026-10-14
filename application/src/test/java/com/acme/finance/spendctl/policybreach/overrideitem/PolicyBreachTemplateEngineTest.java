package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachTemplateEngine engine = PolicyBreachTemplateEngines.defaultPolicyBreachTemplateEngine(Flags.newRegistry());
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("code-44", "label-964");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
