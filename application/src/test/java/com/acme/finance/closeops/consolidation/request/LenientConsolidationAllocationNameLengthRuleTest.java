package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientConsolidationAllocationNameLengthRule rule = new LenientConsolidationAllocationNameLengthRule(86400);
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
