package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnManifestRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        TaxReturnManifestRequiredUnitRule rule = new TaxReturnManifestRequiredUnitRule("tax return manifest needs this field");
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
