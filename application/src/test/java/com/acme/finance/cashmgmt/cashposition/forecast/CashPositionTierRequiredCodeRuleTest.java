package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionTierRequiredCodeRule rule = new CashPositionTierRequiredCodeRule("cash position tier needs an entry");
        CashPositionTier item = CashPositionTiers.newCashPositionTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
