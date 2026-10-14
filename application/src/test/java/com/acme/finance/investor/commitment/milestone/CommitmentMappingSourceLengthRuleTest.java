package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentMappingSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        CommitmentMappingSourceLengthRule rule = new CommitmentMappingSourceLengthRule(86400);
        CommitmentMapping item = CommitmentMappings.newCommitmentMapping("x", "y");
        item.setSource("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
