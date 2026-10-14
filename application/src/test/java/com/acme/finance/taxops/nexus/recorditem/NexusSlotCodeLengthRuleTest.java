package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NexusSlotCodeLengthRule rule = new NexusSlotCodeLengthRule(1000);
        NexusSlot item = NexusSlots.newNexusSlot("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
