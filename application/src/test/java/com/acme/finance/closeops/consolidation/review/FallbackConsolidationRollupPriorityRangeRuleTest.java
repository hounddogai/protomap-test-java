package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationRollupPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        FallbackConsolidationRollupPriorityRangeRule rule = new FallbackConsolidationRollupPriorityRangeRule(32, 255);
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("x", "y");
        item.setPriority(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
