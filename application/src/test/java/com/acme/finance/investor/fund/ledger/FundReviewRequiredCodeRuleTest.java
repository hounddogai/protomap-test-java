package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FundReviewRequiredCodeRule rule = new FundReviewRequiredCodeRule("fund review needs a value");
        FundReview item = FundReviews.newFundReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
