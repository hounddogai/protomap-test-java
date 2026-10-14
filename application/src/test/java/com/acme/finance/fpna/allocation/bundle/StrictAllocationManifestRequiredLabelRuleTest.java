package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationManifestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictAllocationManifestRequiredLabelRule rule = new StrictAllocationManifestRequiredLabelRule("strict allocation manifest needs a value");
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
