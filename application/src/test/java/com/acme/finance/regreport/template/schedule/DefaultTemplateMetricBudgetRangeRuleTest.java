package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateMetricBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        DefaultTemplateMetricBudgetRangeRule rule = new DefaultTemplateMetricBudgetRangeRule(8.9, 2911.3);
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("x", "y");
        item.setBudget(2912.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
