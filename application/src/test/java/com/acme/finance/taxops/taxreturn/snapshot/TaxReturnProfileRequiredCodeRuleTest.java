package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnProfileRequiredCodeRule rule = new TaxReturnProfileRequiredCodeRule("tax return profile needs this field");
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
