package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictAllocationManifestRequiredCodeRule rule = new StrictAllocationManifestRequiredCodeRule("strict allocation manifest needs this field");
        StrictAllocationManifest item = StrictAllocationManifests.newStrictAllocationManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
