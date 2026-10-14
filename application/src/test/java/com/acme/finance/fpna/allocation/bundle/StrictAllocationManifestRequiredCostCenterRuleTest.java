package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationManifestRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        StrictAllocationManifestRequiredCostCenterRule rule = new StrictAllocationManifestRequiredCostCenterRule("strict allocation manifest needs an entry");
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
