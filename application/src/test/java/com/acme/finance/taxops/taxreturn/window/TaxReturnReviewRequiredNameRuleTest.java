package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnReviewRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TaxReturnReviewRequiredNameRule rule = new TaxReturnReviewRequiredNameRule("tax return review needs a value");
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
