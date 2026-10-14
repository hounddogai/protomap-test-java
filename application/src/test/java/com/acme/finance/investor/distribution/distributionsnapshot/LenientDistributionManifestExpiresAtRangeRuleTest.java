package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientDistributionManifestExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        LenientDistributionManifestExpiresAtRangeRule rule = new LenientDistributionManifestExpiresAtRangeRule(64, 3600);
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
