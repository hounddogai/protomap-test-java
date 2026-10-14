package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingGroupRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        RatingGroupRequiredContactEmailRule rule = new RatingGroupRequiredContactEmailRule("rating group needs this field");
        RatingGroup item = RatingGroups.newRatingGroup("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
