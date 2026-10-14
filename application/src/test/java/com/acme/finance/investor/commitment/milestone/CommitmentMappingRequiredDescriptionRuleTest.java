package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentMappingRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        CommitmentMappingRequiredDescriptionRule rule = new CommitmentMappingRequiredDescriptionRule("commitment mapping needs a value");
        CommitmentMapping item = CommitmentMappings.newCommitmentMapping("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
