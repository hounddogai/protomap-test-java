package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackConsolidationAllocationApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        FallbackConsolidationAllocationApprovalLimitRangeRule rule = new FallbackConsolidationAllocationApprovalLimitRangeRule(1.6, 1066.1);
        FallbackConsolidationAllocation item = FallbackConsolidationAllocations.newFallbackConsolidationAllocation("x", "y");
        item.setApprovalLimit(1067.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
