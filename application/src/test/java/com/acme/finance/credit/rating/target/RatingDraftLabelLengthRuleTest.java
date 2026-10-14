package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RatingDraftLabelLengthRule rule = new RatingDraftLabelLengthRule(80);
        RatingDraft item = RatingDrafts.newRatingDraft("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
