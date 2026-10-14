package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusRequestNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        NexusRequestNotesLengthRule rule = new NexusRequestNotesLengthRule(64);
        NexusRequest item = NexusRequests.newNexusRequest("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
