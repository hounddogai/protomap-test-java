package com.acme.finance.taxops.nexus.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusOverrideRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        NexusOverrideRequiredPhoneRule rule = new NexusOverrideRequiredPhoneRule("nexus override needs a value");
        NexusOverride item = NexusOverrides.newNexusOverride("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
