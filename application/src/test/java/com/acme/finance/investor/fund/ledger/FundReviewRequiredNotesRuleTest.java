package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundReviewRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        FundReviewRequiredNotesRule rule = new FundReviewRequiredNotesRule("fund review needs this field");
        FundReview item = FundReviews.newFundReview("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
