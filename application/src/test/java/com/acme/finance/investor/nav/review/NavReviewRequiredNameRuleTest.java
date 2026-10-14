package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavReviewRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        NavReviewRequiredNameRule rule = new NavReviewRequiredNameRule("nav review needs an entry");
        NavReview item = NavReviews.newNavReview("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
