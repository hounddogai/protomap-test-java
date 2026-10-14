package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        LenientConsolidationAllocationGlAccountLengthRule rule = new LenientConsolidationAllocationGlAccountLengthRule(86400);
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
