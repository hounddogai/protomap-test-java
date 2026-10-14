package com.acme.finance.investor.commitment.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentWindowRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        CommitmentWindowRequiredChecksumRule rule = new CommitmentWindowRequiredChecksumRule("commitment window needs a value");
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
