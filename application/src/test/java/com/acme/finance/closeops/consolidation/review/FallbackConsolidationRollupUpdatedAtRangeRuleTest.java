package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationRollupUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        FallbackConsolidationRollupUpdatedAtRangeRule rule = new FallbackConsolidationRollupUpdatedAtRangeRule(120, 255);
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
