package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRightOfUseMilestoneSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        RollingRightOfUseMilestoneSourceLengthRule rule = new RollingRightOfUseMilestoneSourceLengthRule(1000);
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
