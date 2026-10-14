package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverAllocationRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DriverAllocationRequiredNameRule rule = new DriverAllocationRequiredNameRule("driver allocation needs this field");
        DriverAllocation item = DriverAllocations.newDriverAllocation("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
