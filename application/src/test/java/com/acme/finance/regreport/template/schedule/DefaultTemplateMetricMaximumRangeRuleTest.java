package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateMetricMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        DefaultTemplateMetricMaximumRangeRule rule = new DefaultTemplateMetricMaximumRangeRule(8.4, 3419.8);
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("x", "y");
        item.setMaximum(3421.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
