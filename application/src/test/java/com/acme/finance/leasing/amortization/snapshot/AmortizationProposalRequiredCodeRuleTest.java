package com.acme.finance.leasing.amortization.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AmortizationProposalRequiredCodeRule rule = new AmortizationProposalRequiredCodeRule("amortization proposal needs a value");
        AmortizationProposal item = AmortizationProposals.newAmortizationProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
