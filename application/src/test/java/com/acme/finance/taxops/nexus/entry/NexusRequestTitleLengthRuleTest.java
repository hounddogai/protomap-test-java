package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        NexusRequestTitleLengthRule rule = new NexusRequestTitleLengthRule(16);
        NexusRequest item = NexusRequests.newNexusRequest("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
