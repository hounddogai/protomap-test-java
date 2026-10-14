package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PlanVersionAssignmentRequiredLabelRule rule = new PlanVersionAssignmentRequiredLabelRule("plan version assignment needs an entry");
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
