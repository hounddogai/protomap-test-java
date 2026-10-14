package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanMetricTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ScheduledHeadcountPlanMetricTaxRateRangeRule rule = new ScheduledHeadcountPlanMetricTaxRateRangeRule(4.3, 1798.1);
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("x", "y");
        item.setTaxRate(1799.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
