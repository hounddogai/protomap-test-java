package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedTemplateMetricGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        CappedTemplateMetricGlAccountLengthRule rule = new CappedTemplateMetricGlAccountLengthRule(1000);
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("x", "y");
        item.setGlAccount("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
