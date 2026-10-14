package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentPreferenceAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        CommitmentPreferenceAttemptsRangeRule rule = new CommitmentPreferenceAttemptsRangeRule(1000, 3600);
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
