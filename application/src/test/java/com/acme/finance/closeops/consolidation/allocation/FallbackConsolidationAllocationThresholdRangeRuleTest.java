package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationAllocationThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        FallbackConsolidationAllocationThresholdRangeRule rule = new FallbackConsolidationAllocationThresholdRangeRule(1.9, 1694.9);
        FallbackConsolidationAllocation item = FallbackConsolidationAllocations.newFallbackConsolidationAllocation("x", "y");
        item.setThreshold(1696.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
