package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackDistributionManifestLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        FallbackDistributionManifestLedgerCodeLengthRule rule = new FallbackDistributionManifestLedgerCodeLengthRule(3600);
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("x", "y");
        item.setLedgerCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
