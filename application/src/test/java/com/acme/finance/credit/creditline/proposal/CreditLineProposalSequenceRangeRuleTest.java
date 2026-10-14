package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineProposalSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        CreditLineProposalSequenceRangeRule rule = new CreditLineProposalSequenceRangeRule(3600, 3600);
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
