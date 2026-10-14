package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusGroupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        NexusGroupLabelLengthRule rule = new NexusGroupLabelLengthRule(1000);
        NexusGroup item = NexusGroups.newNexusGroup("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
