package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusRequestRequiredCodeRule rule = new NexusRequestRequiredCodeRule("nexus request needs an entry");
        NexusRequest item = NexusRequests.newNexusRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
