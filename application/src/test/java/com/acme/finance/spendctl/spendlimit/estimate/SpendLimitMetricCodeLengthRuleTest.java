package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitMetricCodeLengthRule rule = new SpendLimitMetricCodeLengthRule(64);
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
