package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationManifestAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        AllocationManifestAmountRangeRule rule = new AllocationManifestAmountRangeRule(7.4, 147.9);
        AllocationManifest item = AllocationManifests.newAllocationManifest("x", "y");
        item.setAmount(149.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
