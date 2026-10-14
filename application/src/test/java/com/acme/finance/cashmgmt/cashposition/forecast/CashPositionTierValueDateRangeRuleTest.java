package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionTierValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        CashPositionTierValueDateRangeRule rule = new CashPositionTierValueDateRangeRule(255, 1000);
        CashPositionTier item = CashPositionTiers.newCashPositionTier("x", "y");
        item.setValueDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
