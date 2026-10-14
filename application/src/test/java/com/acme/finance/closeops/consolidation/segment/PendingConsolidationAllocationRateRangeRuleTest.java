package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingConsolidationAllocationRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        PendingConsolidationAllocationRateRangeRule rule = new PendingConsolidationAllocationRateRangeRule(6.2, 397.9);
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("x", "y");
        item.setRate(399.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
