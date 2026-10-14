package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanOverrideStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ScheduledHeadcountPlanOverrideStartsAtRangeRule rule = new ScheduledHeadcountPlanOverrideStartsAtRangeRule(3600, 86400);
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
