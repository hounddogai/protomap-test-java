package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PendingHeadcountPlanOverrideLabelLengthRule rule = new PendingHeadcountPlanOverrideLabelLengthRule(3600);
        PendingHeadcountPlanOverride item = PendingHeadcountPlanOverrides.newPendingHeadcountPlanOverride("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
