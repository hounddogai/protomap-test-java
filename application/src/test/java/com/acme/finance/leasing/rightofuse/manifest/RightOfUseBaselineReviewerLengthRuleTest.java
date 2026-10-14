package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseBaselineReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        RightOfUseBaselineReviewerLengthRule rule = new RightOfUseBaselineReviewerLengthRule(120);
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("x", "y");
        item.setReviewer("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
