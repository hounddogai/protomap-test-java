package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingGroupRequiredCodeRule rule = new RatingGroupRequiredCodeRule("rating group needs a value");
        RatingGroup item = RatingGroups.newRatingGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
