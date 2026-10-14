package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverAllocationRequiredCodeRule rule = new DriverAllocationRequiredCodeRule("driver allocation needs a value");
        DriverAllocation item = DriverAllocations.newDriverAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
