package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverReviewRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        DriverReviewRequiredEntityCodeRule rule = new DriverReviewRequiredEntityCodeRule("driver review needs an entry");
        DriverReview item = DriverReviews.newDriverReview("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
