package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverAllocationCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        DriverAllocationCounterpartyLengthRule rule = new DriverAllocationCounterpartyLengthRule(1000);
        DriverAllocation item = DriverAllocations.newDriverAllocation("x", "y");
        item.setCounterparty("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
