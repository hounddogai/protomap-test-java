package com.acme.finance.taxops.nexus.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusOverrideRequiredCodeRule rule = new NexusOverrideRequiredCodeRule("nexus override needs this field");
        NexusOverride item = NexusOverrides.newNexusOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
