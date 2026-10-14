package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantMetricRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        CovenantMetricRequiredEntityCodeRule rule = new CovenantMetricRequiredEntityCodeRule("covenant metric needs an entry");
        CovenantMetric item = CovenantMetrics.newCovenantMetric("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
