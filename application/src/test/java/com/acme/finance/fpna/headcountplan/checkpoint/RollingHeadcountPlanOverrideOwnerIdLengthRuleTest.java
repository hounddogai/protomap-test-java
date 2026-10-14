package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanOverrideOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        RollingHeadcountPlanOverrideOwnerIdLengthRule rule = new RollingHeadcountPlanOverrideOwnerIdLengthRule(80);
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("x", "y");
        item.setOwnerId("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
