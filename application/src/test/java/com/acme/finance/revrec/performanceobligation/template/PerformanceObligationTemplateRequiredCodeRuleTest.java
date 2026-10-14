package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PerformanceObligationTemplateRequiredCodeRule rule = new PerformanceObligationTemplateRequiredCodeRule("performance obligation template needs a value");
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
