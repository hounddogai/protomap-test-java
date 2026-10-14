package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantMetricRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CovenantMetricRequiredNameRule rule = new CovenantMetricRequiredNameRule("covenant metric needs this field");
        CovenantMetric item = CovenantMetrics.newCovenantMetric("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
