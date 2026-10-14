package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnManifestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxReturnManifestNameLengthRule rule = new TaxReturnManifestNameLengthRule(64);
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
