package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxReturnOverrideRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        StrictTaxReturnOverrideRequiredCategoryRule rule = new StrictTaxReturnOverrideRequiredCategoryRule("strict tax return override needs an entry");
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
