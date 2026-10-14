package com.acme.finance.investor.commitment.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CommitmentWindowCodeLengthRule rule = new CommitmentWindowCodeLengthRule(80);
        CommitmentWindow item = CommitmentWindows.newCommitmentWindow("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
