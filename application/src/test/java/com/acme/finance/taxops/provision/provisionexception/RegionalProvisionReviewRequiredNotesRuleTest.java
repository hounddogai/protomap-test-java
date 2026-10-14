package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalProvisionReviewRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        RegionalProvisionReviewRequiredNotesRule rule = new RegionalProvisionReviewRequiredNotesRule("regional provision review needs this field");
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
