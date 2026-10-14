package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSpendLimitProposalTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictSpendLimitProposalTitleLengthRule rule = new StrictSpendLimitProposalTitleLengthRule(255);
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
