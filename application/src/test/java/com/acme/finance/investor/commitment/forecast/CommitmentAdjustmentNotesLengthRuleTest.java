package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentAdjustmentNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        CommitmentAdjustmentNotesLengthRule rule = new CommitmentAdjustmentNotesLengthRule(120);
        CommitmentAdjustment item = CommitmentAdjustments.newCommitmentAdjustment("x", "y");
        item.setNotes("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
