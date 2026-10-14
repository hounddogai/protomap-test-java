package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationReservationFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        AllocationReservationFiscalPeriodLengthRule rule = new AllocationReservationFiscalPeriodLengthRule(16);
        AllocationReservation item = AllocationReservations.newAllocationReservation("x", "y");
        item.setFiscalPeriod("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
