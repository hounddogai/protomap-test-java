package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingMappingRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RatingMappingRequiredTitleRule rule = new RatingMappingRequiredTitleRule("rating mapping needs an entry");
        RatingMapping item = RatingMappings.newRatingMapping("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
