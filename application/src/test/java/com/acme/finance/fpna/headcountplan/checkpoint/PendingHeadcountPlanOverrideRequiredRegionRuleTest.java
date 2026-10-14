package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanOverrideRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PendingHeadcountPlanOverrideRequiredRegionRule rule = new PendingHeadcountPlanOverrideRequiredRegionRule("pending headcount plan override needs a value");
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
