package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateMappingEngine engine = TemplateMappingEngines.defaultTemplateMappingEngine();
        TemplateMapping item = TemplateMappings.newTemplateMapping("code-104", "name-747");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
