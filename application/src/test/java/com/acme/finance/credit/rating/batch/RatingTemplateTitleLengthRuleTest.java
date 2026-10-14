package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingTemplateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RatingTemplateTitleLengthRule rule = new RatingTemplateTitleLengthRule(80);
        RatingTemplate item = RatingTemplates.newRatingTemplate("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
