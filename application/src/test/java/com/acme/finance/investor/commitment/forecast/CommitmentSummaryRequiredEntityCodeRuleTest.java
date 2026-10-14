package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentSummaryRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        CommitmentSummaryRequiredEntityCodeRule rule = new CommitmentSummaryRequiredEntityCodeRule("commitment summary needs an entry");
        CommitmentSummary item = CommitmentSummaries.newCommitmentSummary("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
