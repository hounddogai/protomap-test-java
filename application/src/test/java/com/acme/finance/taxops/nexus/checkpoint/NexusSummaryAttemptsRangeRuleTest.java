package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusSummaryAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        NexusSummaryAttemptsRangeRule rule = new NexusSummaryAttemptsRangeRule(32, 80);
        NexusSummary item = NexusSummaries.newNexusSummary("x", "y");
        item.setAttempts(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
