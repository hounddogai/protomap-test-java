package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CommitmentAssignmentLabelLengthRule rule = new CommitmentAssignmentLabelLengthRule(3600);
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
