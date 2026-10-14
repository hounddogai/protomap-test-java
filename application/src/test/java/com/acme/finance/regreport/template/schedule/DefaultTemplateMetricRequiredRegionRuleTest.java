package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTemplateMetricRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        DefaultTemplateMetricRequiredRegionRule rule = new DefaultTemplateMetricRequiredRegionRule("default template metric needs an entry");
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
