package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRightOfUseMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingRightOfUseMilestoneCodeLengthRule rule = new RollingRightOfUseMilestoneCodeLengthRule(255);
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
