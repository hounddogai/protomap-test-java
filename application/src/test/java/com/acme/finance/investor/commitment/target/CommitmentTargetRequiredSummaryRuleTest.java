package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentTargetRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CommitmentTargetRequiredSummaryRule rule = new CommitmentTargetRequiredSummaryRule("commitment target needs an entry");
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
