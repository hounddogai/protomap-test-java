package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingDraftCodeLengthRule rule = new RatingDraftCodeLengthRule(255);
        RatingDraft item = RatingDrafts.newRatingDraft("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
