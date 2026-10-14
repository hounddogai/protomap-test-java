package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxReturnOverrideCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        StrictTaxReturnOverrideCategoryLengthRule rule = new StrictTaxReturnOverrideCategoryLengthRule(80);
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("x", "y");
        item.setCategory("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
