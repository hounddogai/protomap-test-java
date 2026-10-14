package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusEntryRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        NexusEntryRequiredTimezoneRule rule = new NexusEntryRequiredTimezoneRule("nexus entry needs a value");
        NexusEntry item = NexusEntries.newNexusEntry("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
