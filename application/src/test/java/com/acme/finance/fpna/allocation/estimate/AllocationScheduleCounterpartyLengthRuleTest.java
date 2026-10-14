package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationScheduleCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        AllocationScheduleCounterpartyLengthRule rule = new AllocationScheduleCounterpartyLengthRule(1000);
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("x", "y");
        item.setCounterparty("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
