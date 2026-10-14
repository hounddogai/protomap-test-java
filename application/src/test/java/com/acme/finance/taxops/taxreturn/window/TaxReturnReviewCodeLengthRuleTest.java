package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxReturnReviewCodeLengthRule rule = new TaxReturnReviewCodeLengthRule(32);
        TaxReturnReview item = TaxReturnReviews.newTaxReturnReview("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
