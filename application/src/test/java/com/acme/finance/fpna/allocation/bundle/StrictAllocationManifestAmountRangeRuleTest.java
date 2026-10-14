package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationManifestAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        StrictAllocationManifestAmountRangeRule rule = new StrictAllocationManifestAmountRangeRule(0.3, 2860.9);
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("x", "y");
        item.setAmount(2862.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
