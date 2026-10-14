package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalProvisionReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalProvisionReviewCodeLengthRule rule = new RegionalProvisionReviewCodeLengthRule(3600);
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
