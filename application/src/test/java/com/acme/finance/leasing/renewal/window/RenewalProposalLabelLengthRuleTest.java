package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalProposalLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RenewalProposalLabelLengthRule rule = new RenewalProposalLabelLengthRule(255);
        RenewalProposal item = RenewalProposals.newRenewalProposal("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
