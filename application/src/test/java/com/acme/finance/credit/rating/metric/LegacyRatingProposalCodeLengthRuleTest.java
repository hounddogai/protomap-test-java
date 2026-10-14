package com.acme.finance.credit.rating.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRatingProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyRatingProposalCodeLengthRule rule = new LegacyRatingProposalCodeLengthRule(64);
        LegacyRatingProposal item = LegacyRatingProposals.newLegacyRatingProposal("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
