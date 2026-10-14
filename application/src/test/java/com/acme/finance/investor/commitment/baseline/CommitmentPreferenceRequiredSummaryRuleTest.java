package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentPreferenceRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CommitmentPreferenceRequiredSummaryRule rule = new CommitmentPreferenceRequiredSummaryRule("commitment preference needs this field");
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
