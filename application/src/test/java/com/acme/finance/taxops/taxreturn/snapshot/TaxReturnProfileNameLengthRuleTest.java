package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnProfileNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxReturnProfileNameLengthRule rule = new TaxReturnProfileNameLengthRule(255);
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
