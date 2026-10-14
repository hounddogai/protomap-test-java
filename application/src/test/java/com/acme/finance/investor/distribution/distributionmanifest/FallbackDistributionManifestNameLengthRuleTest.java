package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDistributionManifestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FallbackDistributionManifestNameLengthRule rule = new FallbackDistributionManifestNameLengthRule(16);
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
