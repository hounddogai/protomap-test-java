package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTemplateEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        PerformanceObligationTemplateEntityCodeLengthRule rule = new PerformanceObligationTemplateEntityCodeLengthRule(16);
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("x", "y");
        item.setEntityCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
