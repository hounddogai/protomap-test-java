package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SpendLimitMetricRequiredCodeRule rule = new SpendLimitMetricRequiredCodeRule("spend limit metric needs an entry");
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
