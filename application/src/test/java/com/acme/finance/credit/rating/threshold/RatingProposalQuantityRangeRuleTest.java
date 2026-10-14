package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingProposalQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        RatingProposalQuantityRangeRule rule = new RatingProposalQuantityRangeRule(86400, 86400);
        RatingProposal item = RatingProposals.newRatingProposal("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
