package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionWindowTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CashPositionWindowTenorDaysRangeRule rule = new CashPositionWindowTenorDaysRangeRule(80, 86400);
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
