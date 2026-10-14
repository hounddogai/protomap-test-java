package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentMappingRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        CommitmentMappingRequiredSourceRule rule = new CommitmentMappingRequiredSourceRule("commitment mapping needs a value");
        CommitmentMapping item = CommitmentMappings.newCommitmentMapping("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
