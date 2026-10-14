package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingConsolidationAllocationCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PendingConsolidationAllocationCreatedAtRangeRule rule = new PendingConsolidationAllocationCreatedAtRangeRule(64, 1000);
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
