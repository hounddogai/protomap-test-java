package com.acme.finance.cashmgmt.cashposition.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionMetricRequiredCodeRule rule = new CashPositionMetricRequiredCodeRule("cash position metric needs an entry");
        CashPositionMetric item = CashPositionMetrics.newCashPositionMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
