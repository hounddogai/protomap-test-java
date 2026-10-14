package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanTargetPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        HeadcountPlanTargetPriorityRangeRule rule = new HeadcountPlanTargetPriorityRangeRule(32, 64);
        HeadcountPlanTarget item = HeadcountPlanTargets.newHeadcountPlanTarget("x", "y");
        item.setPriority(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
