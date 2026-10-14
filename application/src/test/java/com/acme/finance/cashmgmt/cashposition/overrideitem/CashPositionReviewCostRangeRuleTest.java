package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionReviewCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        CashPositionReviewCostRangeRule rule = new CashPositionReviewCostRangeRule(10.0, 2870.3);
        CashPositionReview item = CashPositionReviews.newCashPositionReview("x", "y");
        item.setCost(2871.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
