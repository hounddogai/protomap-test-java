package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallReviewTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CapitalCallReviewTenorDaysRangeRule rule = new CapitalCallReviewTenorDaysRangeRule(32, 120);
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("x", "y");
        item.setTenorDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
