package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalProposalCodeLengthRule rule = new RenewalProposalCodeLengthRule(32);
        RenewalProposal item = RenewalProposals.newRenewalProposal("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
