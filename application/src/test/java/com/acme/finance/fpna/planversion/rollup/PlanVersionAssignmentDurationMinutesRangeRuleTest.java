package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAssignmentDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PlanVersionAssignmentDurationMinutesRangeRule rule = new PlanVersionAssignmentDurationMinutesRangeRule(1000, 3600);
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
