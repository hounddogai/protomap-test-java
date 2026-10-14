package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRenewalProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalRenewalProposalCodeLengthRule rule = new GlobalRenewalProposalCodeLengthRule(80);
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
