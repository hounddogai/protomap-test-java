package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CashPositionTierRequiredNameRule rule = new CashPositionTierRequiredNameRule("cash position tier needs an entry");
        CashPositionTier item = CashPositionTiers.newCashPositionTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
