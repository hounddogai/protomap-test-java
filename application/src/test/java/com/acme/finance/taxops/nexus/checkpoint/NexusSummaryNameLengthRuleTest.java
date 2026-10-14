package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusSummaryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        NexusSummaryNameLengthRule rule = new NexusSummaryNameLengthRule(3600);
        NexusSummary item = NexusSummaries.newNexusSummary("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
