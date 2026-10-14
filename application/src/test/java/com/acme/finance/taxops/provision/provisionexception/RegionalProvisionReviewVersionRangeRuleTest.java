package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalProvisionReviewVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        RegionalProvisionReviewVersionRangeRule rule = new RegionalProvisionReviewVersionRangeRule(120, 86400);
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
