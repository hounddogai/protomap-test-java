package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CapitalCallReviewRequiredCodeRule rule = new CapitalCallReviewRequiredCodeRule("capital call review needs an entry");
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
