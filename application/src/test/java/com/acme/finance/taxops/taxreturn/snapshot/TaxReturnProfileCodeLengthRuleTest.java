package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxReturnProfileCodeLengthRule rule = new TaxReturnProfileCodeLengthRule(64);
        TaxReturnProfile item = TaxReturnProfiles.newTaxReturnProfile("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
