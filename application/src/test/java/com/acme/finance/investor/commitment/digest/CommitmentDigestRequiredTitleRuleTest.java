package com.acme.finance.investor.commitment.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentDigestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CommitmentDigestRequiredTitleRule rule = new CommitmentDigestRequiredTitleRule("commitment digest needs an entry");
        CommitmentDigest item = CommitmentDigests.newCommitmentDigest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
