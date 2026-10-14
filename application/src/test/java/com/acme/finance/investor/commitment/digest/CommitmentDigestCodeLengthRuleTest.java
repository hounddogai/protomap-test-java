package com.acme.finance.investor.commitment.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CommitmentDigestCodeLengthRule rule = new CommitmentDigestCodeLengthRule(80);
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
