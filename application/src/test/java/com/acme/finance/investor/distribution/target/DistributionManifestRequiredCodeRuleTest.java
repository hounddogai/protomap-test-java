package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionManifestRequiredCodeRule rule = new DistributionManifestRequiredCodeRule("distribution manifest needs an entry");
        DistributionManifest item = DistributionManifests.newDistributionManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
