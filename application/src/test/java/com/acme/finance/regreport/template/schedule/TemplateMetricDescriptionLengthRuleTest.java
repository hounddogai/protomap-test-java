package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateMetricDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        TemplateMetricDescriptionLengthRule rule = new TemplateMetricDescriptionLengthRule(16);
        TemplateMetric item = TemplateMetrics.newTemplateMetric("x", "y");
        item.setDescription("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
