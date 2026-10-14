package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverReviewAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DriverReviewAmountRangeRule rule = new DriverReviewAmountRangeRule(9.4, 2640.7);
        DriverReview item = DriverReviews.newDriverReview("x", "y");
        item.setAmount(2642.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
