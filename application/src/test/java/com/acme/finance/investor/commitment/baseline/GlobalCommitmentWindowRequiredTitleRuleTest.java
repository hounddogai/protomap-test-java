package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentWindowRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalCommitmentWindowRequiredTitleRule rule = new GlobalCommitmentWindowRequiredTitleRule("global commitment window needs a value");
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
