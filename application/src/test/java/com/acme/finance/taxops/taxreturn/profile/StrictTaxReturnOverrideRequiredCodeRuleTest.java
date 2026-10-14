package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxReturnOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictTaxReturnOverrideRequiredCodeRule rule = new StrictTaxReturnOverrideRequiredCodeRule("strict tax return override needs an entry");
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
