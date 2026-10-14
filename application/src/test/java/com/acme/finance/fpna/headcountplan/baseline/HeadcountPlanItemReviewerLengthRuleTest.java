package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanItemReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        HeadcountPlanItemReviewerLengthRule rule = new HeadcountPlanItemReviewerLengthRule(1000);
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("x", "y");
        item.setReviewer("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
