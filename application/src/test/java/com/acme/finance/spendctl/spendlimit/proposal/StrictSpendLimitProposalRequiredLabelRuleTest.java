package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSpendLimitProposalRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictSpendLimitProposalRequiredLabelRule rule = new StrictSpendLimitProposalRequiredLabelRule("strict spend limit proposal needs a value");
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
