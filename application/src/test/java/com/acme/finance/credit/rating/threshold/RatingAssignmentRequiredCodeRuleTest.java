package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingAssignmentRequiredCodeRule rule = new RatingAssignmentRequiredCodeRule("rating assignment needs an entry");
        RatingAssignment item = RatingAssignments.newRatingAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
