package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanOverrideRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ScheduledHeadcountPlanOverrideRevisionRangeRule rule = new ScheduledHeadcountPlanOverrideRevisionRangeRule(16, 86400);
        ScheduledHeadcountPlanOverride item = ScheduledHeadcountPlanOverrides.newScheduledHeadcountPlanOverride("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
