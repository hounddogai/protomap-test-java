package com.acme.finance.investor.commitment.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentDigestRequiredCodeRule rule = new CommitmentDigestRequiredCodeRule("commitment digest needs an entry");
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
