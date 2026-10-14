package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSpendLimitProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictSpendLimitProposalRequiredCodeRule rule = new StrictSpendLimitProposalRequiredCodeRule("strict spend limit proposal needs this field");
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
