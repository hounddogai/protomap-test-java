package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionReviewRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ProvisionReviewRequiredTimezoneRule rule = new ProvisionReviewRequiredTimezoneRule("provision review needs an entry");
        ProvisionReview item = ProvisionReviews.newProvisionReview("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
