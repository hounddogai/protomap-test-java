package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanAssignmentRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        HeadcountPlanAssignmentRequiredCounterpartyRule rule = new HeadcountPlanAssignmentRequiredCounterpartyRule("headcount plan assignment needs an entry");
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
