package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnBaselineReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        TaxReturnBaselineReviewerLengthRule rule = new TaxReturnBaselineReviewerLengthRule(1000);
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("x", "y");
        item.setReviewer("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
