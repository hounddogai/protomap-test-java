package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxReturnPreferenceCodeLengthRule rule = new TaxReturnPreferenceCodeLengthRule(80);
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
