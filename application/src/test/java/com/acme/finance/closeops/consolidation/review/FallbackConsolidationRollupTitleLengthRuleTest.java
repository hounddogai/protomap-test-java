package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackConsolidationRollupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FallbackConsolidationRollupTitleLengthRule rule = new FallbackConsolidationRollupTitleLengthRule(80);
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
