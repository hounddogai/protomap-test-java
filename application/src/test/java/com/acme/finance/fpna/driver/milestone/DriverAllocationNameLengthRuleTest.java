package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverAllocationNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DriverAllocationNameLengthRule rule = new DriverAllocationNameLengthRule(255);
        DriverAllocation item = DriverAllocations.newDriverAllocation("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
