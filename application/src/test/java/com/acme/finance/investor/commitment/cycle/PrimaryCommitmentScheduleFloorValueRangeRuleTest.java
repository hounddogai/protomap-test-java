package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentScheduleFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        PrimaryCommitmentScheduleFloorValueRangeRule rule = new PrimaryCommitmentScheduleFloorValueRangeRule(9.1, 2066.0);
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("x", "y");
        item.setFloorValue(2067.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
