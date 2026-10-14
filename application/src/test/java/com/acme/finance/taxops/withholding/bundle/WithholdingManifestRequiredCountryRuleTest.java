package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingManifestRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        WithholdingManifestRequiredCountryRule rule = new WithholdingManifestRequiredCountryRule("withholding manifest needs an entry");
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
