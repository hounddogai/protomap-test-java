package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingProposalNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RatingProposalNameLengthRule rule = new RatingProposalNameLengthRule(32);
        RatingProposal item = RatingProposals.newRatingProposal("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
