package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusGroupPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        NexusGroupPhoneLengthRule rule = new NexusGroupPhoneLengthRule(1000);
        NexusGroup item = NexusGroups.newNexusGroup("x", "y");
        item.setPhone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
