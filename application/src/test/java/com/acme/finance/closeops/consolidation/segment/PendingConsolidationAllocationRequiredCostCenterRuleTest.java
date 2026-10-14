package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingConsolidationAllocationRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        PendingConsolidationAllocationRequiredCostCenterRule rule = new PendingConsolidationAllocationRequiredCostCenterRule(
                "pending consolidation allocation needs this field");
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
