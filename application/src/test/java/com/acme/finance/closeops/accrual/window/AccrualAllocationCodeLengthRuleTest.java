package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualAllocationCodeLengthRule rule = new AccrualAllocationCodeLengthRule(16);
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
