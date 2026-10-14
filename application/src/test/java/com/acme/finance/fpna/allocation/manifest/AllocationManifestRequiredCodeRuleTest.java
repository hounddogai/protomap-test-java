package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationManifestRequiredCodeRule rule = new AllocationManifestRequiredCodeRule("allocation manifest needs this field");
        AllocationManifest item = AllocationManifests.newAllocationManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
