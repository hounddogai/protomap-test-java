package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnPreferenceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxReturnPreferenceTitleLengthRule rule = new TaxReturnPreferenceTitleLengthRule(255);
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
