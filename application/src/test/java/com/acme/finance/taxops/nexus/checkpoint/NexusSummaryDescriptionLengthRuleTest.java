package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusSummaryDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        NexusSummaryDescriptionLengthRule rule = new NexusSummaryDescriptionLengthRule(3600);
        NexusSummary item = NexusSummaries.newNexusSummary("x", "y");
        item.setDescription("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
