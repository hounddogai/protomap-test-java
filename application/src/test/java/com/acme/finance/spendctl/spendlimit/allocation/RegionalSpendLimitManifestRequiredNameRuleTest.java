package com.acme.finance.spendctl.spendlimit.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalSpendLimitManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalSpendLimitManifestRequiredNameRule rule = new RegionalSpendLimitManifestRequiredNameRule("regional spend limit manifest needs this field");
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
