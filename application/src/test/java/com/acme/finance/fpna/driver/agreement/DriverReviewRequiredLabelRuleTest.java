package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DriverReviewRequiredLabelRule rule = new DriverReviewRequiredLabelRule("driver review needs an entry");
        DriverReview item = DriverReviews.newDriverReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
