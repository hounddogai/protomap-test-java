package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionQuotaRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        CashPositionQuotaRequiredCostCenterRule rule = new CashPositionQuotaRequiredCostCenterRule("cash position quota needs an entry");
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
