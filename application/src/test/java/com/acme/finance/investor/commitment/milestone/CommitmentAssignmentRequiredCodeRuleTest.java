package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentAssignmentRequiredCodeRule rule = new CommitmentAssignmentRequiredCodeRule("commitment assignment needs an entry");
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
