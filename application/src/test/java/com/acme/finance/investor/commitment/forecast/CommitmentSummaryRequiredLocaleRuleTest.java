package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentSummaryRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        CommitmentSummaryRequiredLocaleRule rule = new CommitmentSummaryRequiredLocaleRule("commitment summary needs a value");
        CommitmentSummary item = CommitmentSummaries.newCommitmentSummary("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
