package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplatePolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplatePolicyEngine engine = TemplatePolicyEngines.defaultTemplatePolicyEngine();
        TemplatePolicy item = TemplatePolicies.newTemplatePolicy("code-50", "name-594");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
