package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentWindowLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        GlobalCommitmentWindowLocaleLengthRule rule = new GlobalCommitmentWindowLocaleLengthRule(120);
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("x", "y");
        item.setLocale("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
