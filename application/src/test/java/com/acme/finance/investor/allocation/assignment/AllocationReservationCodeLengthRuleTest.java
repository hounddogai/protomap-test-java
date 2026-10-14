package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationReservationCodeLengthRule rule = new AllocationReservationCodeLengthRule(32);
        AllocationReservation item = AllocationReservations.newAllocationReservation("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
