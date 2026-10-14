package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingTemplateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RatingTemplateRequiredTitleRule rule = new RatingTemplateRequiredTitleRule("rating template needs an entry");
        RatingTemplate item = RatingTemplates.newRatingTemplate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
