package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineMetricLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        CreditLineMetricLedgerCodeLengthRule rule = new CreditLineMetricLedgerCodeLengthRule(16);
        CreditLineMetric item = CreditLineMetrics.newCreditLineMetric("x", "y");
        item.setLedgerCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
