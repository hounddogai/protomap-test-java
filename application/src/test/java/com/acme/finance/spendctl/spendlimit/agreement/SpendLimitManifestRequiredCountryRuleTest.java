package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitManifestRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        SpendLimitManifestRequiredCountryRule rule = new SpendLimitManifestRequiredCountryRule("spend limit manifest needs this field");
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
