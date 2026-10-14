package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionReviewWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        CashPositionReviewWeightRangeRule rule = new CashPositionReviewWeightRangeRule(9.1, 4769.2);
        CashPositionReview item = CashPositionReviews.newCashPositionReview("x", "y");
        item.setWeight(4770.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
