package com.acme.finance.cashmgmt.cashposition.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionPreferenceRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        CashPositionPreferenceRequiredUnitRule rule = new CashPositionPreferenceRequiredUnitRule("cash position preference needs this field");
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
