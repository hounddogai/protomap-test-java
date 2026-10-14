package com.acme.finance.investor.distribution.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDistributionManifestAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        PendingDistributionManifestAmountRangeRule rule = new PendingDistributionManifestAmountRangeRule(4.2, 3914.6);
        PendingDistributionManifest item = PendingDistributionManifests.newPendingDistributionManifest("x", "y");
        item.setAmount(3916.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
