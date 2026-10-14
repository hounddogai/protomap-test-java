package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CommitmentAgreementCodeLengthRule rule = new CommitmentAgreementCodeLengthRule(1000);
        CommitmentAgreement item = CommitmentAgreements.newCommitmentAgreement("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
