package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRightOfUseMilestoneReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        RollingRightOfUseMilestoneReviewerLengthRule rule = new RollingRightOfUseMilestoneReviewerLengthRule(255);
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("x", "y");
        item.setReviewer("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
