package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingConsolidationAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingConsolidationAllocationRequiredCodeRule rule = new PendingConsolidationAllocationRequiredCodeRule("pending consolidation allocation needs an entry");
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
