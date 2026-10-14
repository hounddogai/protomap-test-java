package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentWindowTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalCommitmentWindowTitleLengthRule rule = new GlobalCommitmentWindowTitleLengthRule(86400);
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
