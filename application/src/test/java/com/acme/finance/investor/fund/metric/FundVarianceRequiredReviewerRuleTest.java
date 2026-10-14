package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundVarianceRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        FundVarianceRequiredReviewerRule rule = new FundVarianceRequiredReviewerRule("fund variance needs an entry");
        FundVariance item = FundVariances.newFundVariance("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
