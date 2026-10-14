package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentAdjustmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CommitmentAdjustmentRequiredNameRule rule = new CommitmentAdjustmentRequiredNameRule("commitment adjustment needs this field");
        CommitmentAdjustment item = CommitmentAdjustments.newCommitmentAdjustment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
