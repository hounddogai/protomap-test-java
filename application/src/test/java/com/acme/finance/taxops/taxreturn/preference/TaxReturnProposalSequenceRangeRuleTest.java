package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnProposalSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        TaxReturnProposalSequenceRangeRule rule = new TaxReturnProposalSequenceRangeRule(16, 32);
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("x", "y");
        item.setSequence(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
