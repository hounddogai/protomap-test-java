package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPreferenceCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        StrictTaxReturnPreferenceCategoryLengthRule rule = new StrictTaxReturnPreferenceCategoryLengthRule(80);
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("x", "y");
        item.setCategory("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
