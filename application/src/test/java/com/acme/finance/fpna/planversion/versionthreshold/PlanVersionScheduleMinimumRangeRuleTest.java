package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionScheduleMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PlanVersionScheduleMinimumRangeRule rule = new PlanVersionScheduleMinimumRangeRule(5.7, 4827.6);
        PlanVersionSchedule item = PlanVersionSchedules.newPlanVersionSchedule("x", "y");
        item.setMinimum(4829.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
