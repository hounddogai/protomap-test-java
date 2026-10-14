package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentPreferenceRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        CommitmentPreferenceRevisionRangeRule rule = new CommitmentPreferenceRevisionRangeRule(3600, 86400);
        CommitmentPreference item = CommitmentPreferences.newCommitmentPreference("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
