package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCommitmentWindowExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        GlobalCommitmentWindowExternalRefLengthRule rule = new GlobalCommitmentWindowExternalRefLengthRule(1000);
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("x", "y");
        item.setExternalRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
