package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedTemplateMetricRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        CappedTemplateMetricRequiredGlAccountRule rule = new CappedTemplateMetricRequiredGlAccountRule("capped template metric needs an entry");
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
