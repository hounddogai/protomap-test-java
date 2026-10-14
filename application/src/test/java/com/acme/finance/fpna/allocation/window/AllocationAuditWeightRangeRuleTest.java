package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAuditWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        AllocationAuditWeightRangeRule rule = new AllocationAuditWeightRangeRule(9.7, 2728.2);
        AllocationAudit item = AllocationAudits.newAllocationAudit("x", "y");
        item.setWeight(2729.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
