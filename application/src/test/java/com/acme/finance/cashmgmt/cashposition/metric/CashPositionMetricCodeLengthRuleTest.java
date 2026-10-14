package com.acme.finance.cashmgmt.cashposition.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionMetricCodeLengthRule rule = new CashPositionMetricCodeLengthRule(64);
        CashPositionMetric item = CashPositionMetrics.newCashPositionMetric("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
