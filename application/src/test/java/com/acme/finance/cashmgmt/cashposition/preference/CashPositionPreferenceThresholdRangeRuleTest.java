package com.acme.finance.cashmgmt.cashposition.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionPreferenceThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        CashPositionPreferenceThresholdRangeRule rule = new CashPositionPreferenceThresholdRangeRule(9.7, 714.9);
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("x", "y");
        item.setThreshold(716.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
