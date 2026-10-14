package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundVarianceReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        FundVarianceReviewerLengthRule rule = new FundVarianceReviewerLengthRule(86400);
        FundVariance item = FundVariances.newFundVariance("x", "y");
        item.setReviewer("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
