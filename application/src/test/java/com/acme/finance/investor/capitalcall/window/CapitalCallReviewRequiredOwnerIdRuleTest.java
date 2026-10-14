package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallReviewRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        CapitalCallReviewRequiredOwnerIdRule rule = new CapitalCallReviewRequiredOwnerIdRule("capital call review needs an entry");
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
