package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverReviewRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverReviewRequiredCodeRule rule = new DriverReviewRequiredCodeRule("driver review needs a value");
        DriverReview item = DriverReviews.newDriverReview("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
