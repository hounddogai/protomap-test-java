package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitMetricLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        SpendLimitMetricLedgerCodeLengthRule rule = new SpendLimitMetricLedgerCodeLengthRule(16);
        SpendLimitMetric item = SpendLimitMetrics.newSpendLimitMetric("x", "y");
        item.setLedgerCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
