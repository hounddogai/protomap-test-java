package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDistributionManifestRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        FallbackDistributionManifestRequiredExternalRefRule rule = new FallbackDistributionManifestRequiredExternalRefRule("fallback distribution manifest needs an entry");
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
