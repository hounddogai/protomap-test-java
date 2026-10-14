package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationRollupRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        AllocationRollupRequiredCostCenterRule rule = new AllocationRollupRequiredCostCenterRule("allocation rollup needs an entry");
        AllocationRollup item = AllocationRollups.newAllocationRollup("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
