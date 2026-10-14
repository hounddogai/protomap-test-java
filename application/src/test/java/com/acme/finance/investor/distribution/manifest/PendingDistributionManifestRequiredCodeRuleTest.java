package com.acme.finance.investor.distribution.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDistributionManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingDistributionManifestRequiredCodeRule rule = new PendingDistributionManifestRequiredCodeRule("pending distribution manifest needs an entry");
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
