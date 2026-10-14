package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanAssignmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        HeadcountPlanAssignmentNameLengthRule rule = new HeadcountPlanAssignmentNameLengthRule(80);
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
