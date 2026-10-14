package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverReviewCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        DriverReviewCeilingRangeRule rule = new DriverReviewCeilingRangeRule(8.9, 2991.1);
        DriverReview item = DriverReviews.newDriverReview("x", "y");
        item.setCeiling(2992.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
