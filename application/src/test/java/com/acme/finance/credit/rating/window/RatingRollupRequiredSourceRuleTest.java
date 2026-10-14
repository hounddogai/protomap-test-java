package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingRollupRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        RatingRollupRequiredSourceRule rule = new RatingRollupRequiredSourceRule("rating rollup needs this field");
        RatingRollup item = RatingRollups.newRatingRollup("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
