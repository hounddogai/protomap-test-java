package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingMetricRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        RollingFilingMetricRequiredDescriptionRule rule = new RollingFilingMetricRequiredDescriptionRule("rolling filing metric needs a value");
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
