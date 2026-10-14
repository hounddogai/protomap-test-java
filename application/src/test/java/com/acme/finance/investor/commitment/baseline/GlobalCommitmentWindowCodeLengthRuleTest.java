package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalCommitmentWindowCodeLengthRule rule = new GlobalCommitmentWindowCodeLengthRule(86400);
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
