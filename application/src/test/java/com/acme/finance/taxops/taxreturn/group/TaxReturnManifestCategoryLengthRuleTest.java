package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnManifestCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        TaxReturnManifestCategoryLengthRule rule = new TaxReturnManifestCategoryLengthRule(64);
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("x", "y");
        item.setCategory("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
