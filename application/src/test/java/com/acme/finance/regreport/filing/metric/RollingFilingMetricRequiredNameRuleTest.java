package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingFilingMetricRequiredNameRule rule = new RollingFilingMetricRequiredNameRule("rolling filing metric needs this field");
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
