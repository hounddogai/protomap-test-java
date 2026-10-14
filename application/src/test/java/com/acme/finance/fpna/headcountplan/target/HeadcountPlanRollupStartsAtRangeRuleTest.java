package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanRollupStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        HeadcountPlanRollupStartsAtRangeRule rule = new HeadcountPlanRollupStartsAtRangeRule(32, 120);
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
