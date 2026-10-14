package com.acme.finance.investor.distribution.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDistributionManifestExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PendingDistributionManifestExternalRefLengthRule rule = new PendingDistributionManifestExternalRefLengthRule(1000);
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("x", "y");
        item.setExternalRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
