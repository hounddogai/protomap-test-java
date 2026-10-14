package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateMetricRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        TemplateMetricRequiredDescriptionRule rule = new TemplateMetricRequiredDescriptionRule("template metric needs an entry");
        TemplateMetric item = TemplateMetrics.newTemplateMetric("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
