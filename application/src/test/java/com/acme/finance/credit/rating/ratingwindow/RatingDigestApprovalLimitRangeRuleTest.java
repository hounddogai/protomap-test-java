package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingDigestApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        RatingDigestApprovalLimitRangeRule rule = new RatingDigestApprovalLimitRangeRule(6.6, 1645.8);
        RatingDigest item = RatingDigests.newRatingDigest("x", "y");
        item.setApprovalLimit(1647.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
