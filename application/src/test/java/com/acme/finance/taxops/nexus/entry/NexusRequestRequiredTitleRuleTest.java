package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        NexusRequestRequiredTitleRule rule = new NexusRequestRequiredTitleRule("nexus request needs an entry");
        NexusRequest item = NexusRequests.newNexusRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
