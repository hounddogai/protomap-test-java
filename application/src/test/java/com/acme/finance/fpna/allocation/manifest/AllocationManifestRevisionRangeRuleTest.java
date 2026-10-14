package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationManifestRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        AllocationManifestRevisionRangeRule rule = new AllocationManifestRevisionRangeRule(80, 255);
        AllocationManifest item = AllocationManifests.newAllocationManifest("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
