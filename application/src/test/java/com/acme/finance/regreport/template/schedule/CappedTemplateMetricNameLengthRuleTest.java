package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedTemplateMetricNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedTemplateMetricNameLengthRule rule = new CappedTemplateMetricNameLengthRule(120);
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
