package com.acme.finance.leasing.amortization.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationProposalSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        AmortizationProposalSummaryLengthRule rule = new AmortizationProposalSummaryLengthRule(255);
        AmortizationProposal item = AmortizationProposals.newAmortizationProposal("x", "y");
        item.setSummary("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
