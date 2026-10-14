package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionReviewRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        CashPositionReviewRequiredChannelRule rule = new CashPositionReviewRequiredChannelRule("cash position review needs a value");
        CashPositionReview item = CashPositionReviews.newCashPositionReview("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
