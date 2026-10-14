package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationReservationCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        AllocationReservationCostRangeRule rule = new AllocationReservationCostRangeRule(6.9, 850.2);
        AllocationReservation item = AllocationReservations.newAllocationReservation("x", "y");
        item.setCost(851.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
