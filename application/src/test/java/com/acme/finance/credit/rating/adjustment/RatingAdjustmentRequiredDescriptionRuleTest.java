package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingAdjustmentRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        RatingAdjustmentRequiredDescriptionRule rule = new RatingAdjustmentRequiredDescriptionRule("rating adjustment needs this field");
        RatingAdjustment item = RatingAdjustments.newRatingAdjustment("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
