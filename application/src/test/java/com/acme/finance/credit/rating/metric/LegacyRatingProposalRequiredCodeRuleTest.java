package com.acme.finance.credit.rating.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRatingProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyRatingProposalRequiredCodeRule rule = new LegacyRatingProposalRequiredCodeRule("legacy rating proposal needs an entry");
        LegacyRatingProposal item = LegacyRatingProposals.newLegacyRatingProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
