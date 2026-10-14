package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusRecordRequiredCodeRule rule = new NexusRecordRequiredCodeRule("nexus record needs a value");
        NexusRecord item = NexusRecords.newNexusRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
