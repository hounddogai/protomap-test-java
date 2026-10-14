package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTemplatePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PerformanceObligationTemplatePhoneLengthRule rule = new PerformanceObligationTemplatePhoneLengthRule(255);
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
