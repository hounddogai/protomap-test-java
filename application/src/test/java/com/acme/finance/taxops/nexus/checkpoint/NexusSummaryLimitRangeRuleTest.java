package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusSummaryLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        NexusSummaryLimitRangeRule rule = new NexusSummaryLimitRangeRule(32, 64);
        NexusSummary item = NexusSummaries.newNexusSummary("x", "y");
        item.setLimit(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
