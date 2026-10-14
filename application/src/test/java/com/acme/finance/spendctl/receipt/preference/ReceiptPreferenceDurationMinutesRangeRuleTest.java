package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptPreferenceDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        ReceiptPreferenceDurationMinutesRangeRule rule = new ReceiptPreferenceDurationMinutesRangeRule(32, 3600);
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
