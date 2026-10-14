package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnReviewInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        TaxReturnReviewInterestRateRangeRule rule = new TaxReturnReviewInterestRateRangeRule(3.8, 404.6);
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("x", "y");
        item.setInterestRate(406.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
