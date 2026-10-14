package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionQuotaRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CashPositionQuotaRequiredTitleRule rule = new CashPositionQuotaRequiredTitleRule("cash position quota needs this field");
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
