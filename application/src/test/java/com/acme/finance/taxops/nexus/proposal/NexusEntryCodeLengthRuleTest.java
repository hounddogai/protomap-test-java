package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NexusEntryCodeLengthRule rule = new NexusEntryCodeLengthRule(255);
        NexusEntry item = NexusEntries.newNexusEntry("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
