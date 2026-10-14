package com.acme.finance.taxops.nexus.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusOverridePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        NexusOverridePhoneLengthRule rule = new NexusOverridePhoneLengthRule(16);
        NexusOverride item = NexusOverrides.newNexusOverride("x", "y");
        item.setPhone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
