package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionQuotaSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        CashPositionQuotaSummaryLengthRule rule = new CashPositionQuotaSummaryLengthRule(120);
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("x", "y");
        item.setSummary("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
