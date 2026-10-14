package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionQuotaCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        CashPositionQuotaCostCenterLengthRule rule = new CashPositionQuotaCostCenterLengthRule(255);
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("x", "y");
        item.setCostCenter("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
