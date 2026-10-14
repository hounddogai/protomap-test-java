package com.acme.finance.investor.commitment.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentWindowRequiredCodeRule rule = new CommitmentWindowRequiredCodeRule("commitment window needs an entry");
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
