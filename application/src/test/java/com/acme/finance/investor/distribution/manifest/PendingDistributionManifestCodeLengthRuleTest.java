package com.acme.finance.investor.distribution.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDistributionManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingDistributionManifestCodeLengthRule rule = new PendingDistributionManifestCodeLengthRule(1000);
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
