package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusRequestRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        NexusRequestRequiredNotesRule rule = new NexusRequestRequiredNotesRule("nexus request needs a value");
        NexusRequest item = NexusRequests.newNexusRequest("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
