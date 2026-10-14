package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanOverrideRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PendingHeadcountPlanOverrideRegionLengthRule rule = new PendingHeadcountPlanOverrideRegionLengthRule(255);
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("x", "y");
        item.setRegion("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
