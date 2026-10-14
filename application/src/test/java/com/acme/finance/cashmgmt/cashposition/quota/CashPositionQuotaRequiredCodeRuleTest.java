package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionQuotaRequiredCodeRule rule = new CashPositionQuotaRequiredCodeRule("cash position quota needs a value");
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
