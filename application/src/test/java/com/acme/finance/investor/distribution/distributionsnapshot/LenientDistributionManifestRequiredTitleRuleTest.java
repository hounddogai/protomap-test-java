package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientDistributionManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientDistributionManifestRequiredTitleRule rule = new LenientDistributionManifestRequiredTitleRule("lenient distribution manifest needs an entry");
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
