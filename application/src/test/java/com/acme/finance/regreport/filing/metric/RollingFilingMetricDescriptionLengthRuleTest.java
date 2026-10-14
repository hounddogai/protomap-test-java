package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingMetricDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        RollingFilingMetricDescriptionLengthRule rule = new RollingFilingMetricDescriptionLengthRule(3600);
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("x", "y");
        item.setDescription("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
