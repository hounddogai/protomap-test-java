package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationAllocationCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ConsolidationAllocationCostCenterLengthRule rule = new ConsolidationAllocationCostCenterLengthRule(64);
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("x", "y");
        item.setCostCenter("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
