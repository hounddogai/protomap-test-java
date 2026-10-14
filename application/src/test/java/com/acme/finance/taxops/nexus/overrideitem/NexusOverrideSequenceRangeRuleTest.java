package com.acme.finance.taxops.nexus.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusOverrideSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        NexusOverrideSequenceRangeRule rule = new NexusOverrideSequenceRangeRule(120, 255);
        NexusOverride item = NexusOverrides.newNexusOverride("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
