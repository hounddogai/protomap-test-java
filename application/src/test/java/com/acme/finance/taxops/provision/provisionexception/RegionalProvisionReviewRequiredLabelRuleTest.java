package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalProvisionReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RegionalProvisionReviewRequiredLabelRule rule = new RegionalProvisionReviewRequiredLabelRule("regional provision review needs a value");
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
