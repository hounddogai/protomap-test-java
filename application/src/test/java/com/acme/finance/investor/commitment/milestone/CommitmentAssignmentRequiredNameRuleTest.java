package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentAssignmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CommitmentAssignmentRequiredNameRule rule = new CommitmentAssignmentRequiredNameRule("commitment assignment needs this field");
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
