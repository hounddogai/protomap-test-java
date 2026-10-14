package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseEstimateRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PeriodCloseEstimateRequiredOwnerIdRule rule = new PeriodCloseEstimateRequiredOwnerIdRule("period close estimate needs a value");
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
