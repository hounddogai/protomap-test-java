package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationRollupPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        AllocationRollupPrincipalRangeRule rule = new AllocationRollupPrincipalRangeRule(1.4, 1285.4);
        AllocationRollup item = AllocationRollups.newAllocationRollup("x", "y");
        item.setPrincipal(1286.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
