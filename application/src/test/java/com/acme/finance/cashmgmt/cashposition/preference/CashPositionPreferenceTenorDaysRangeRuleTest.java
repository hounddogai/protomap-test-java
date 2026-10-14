package com.acme.finance.cashmgmt.cashposition.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionPreferenceTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CashPositionPreferenceTenorDaysRangeRule rule = new CashPositionPreferenceTenorDaysRangeRule(16, 32);
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("x", "y");
        item.setTenorDays(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
