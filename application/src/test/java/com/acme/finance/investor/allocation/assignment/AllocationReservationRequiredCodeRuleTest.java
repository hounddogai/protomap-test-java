package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationReservationRequiredCodeRule rule = new AllocationReservationRequiredCodeRule("allocation reservation needs an entry");
        AllocationReservation item = AllocationReservations.newAllocationReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
