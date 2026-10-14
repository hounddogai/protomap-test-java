package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentTargetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CommitmentTargetRequiredTitleRule rule = new CommitmentTargetRequiredTitleRule("commitment target needs an entry");
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
