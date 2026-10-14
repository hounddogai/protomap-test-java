package com.acme.finance.credit.rating.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRatingProposalRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LegacyRatingProposalRequiredUnitRule rule = new LegacyRatingProposalRequiredUnitRule("legacy rating proposal needs this field");
        LegacyRatingProposal item = LegacyRatingProposals.newLegacyRatingProposal("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
