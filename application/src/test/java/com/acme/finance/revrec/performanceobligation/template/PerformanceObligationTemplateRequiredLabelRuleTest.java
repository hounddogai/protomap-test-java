package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTemplateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PerformanceObligationTemplateRequiredLabelRule rule = new PerformanceObligationTemplateRequiredLabelRule("performance obligation template needs an entry");
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
