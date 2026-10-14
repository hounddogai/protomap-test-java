package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTemplateMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultTemplateMetricCodeLengthRule rule = new DefaultTemplateMetricCodeLengthRule(1000);
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
