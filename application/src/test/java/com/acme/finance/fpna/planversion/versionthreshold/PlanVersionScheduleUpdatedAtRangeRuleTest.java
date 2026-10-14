package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionScheduleUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PlanVersionScheduleUpdatedAtRangeRule rule = new PlanVersionScheduleUpdatedAtRangeRule(255, 86400);
        PlanVersionSchedule item = PlanVersionSchedules.newPlanVersionSchedule("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
