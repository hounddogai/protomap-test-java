package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationManifestRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        AllocationManifestRequiredSummaryRule rule = new AllocationManifestRequiredSummaryRule("allocation manifest needs an entry");
        AllocationManifest item = AllocationManifests.newAllocationManifest("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
