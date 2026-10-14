package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        LenientConsolidationAllocationUpdatedAtRangeRule rule = new LenientConsolidationAllocationUpdatedAtRangeRule(16, 255);
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
