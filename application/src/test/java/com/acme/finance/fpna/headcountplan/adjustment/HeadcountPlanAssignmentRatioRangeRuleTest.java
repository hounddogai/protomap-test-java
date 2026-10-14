package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanAssignmentRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        HeadcountPlanAssignmentRatioRangeRule rule = new HeadcountPlanAssignmentRatioRangeRule(4.6, 893.4);
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("x", "y");
        item.setRatio(894.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
