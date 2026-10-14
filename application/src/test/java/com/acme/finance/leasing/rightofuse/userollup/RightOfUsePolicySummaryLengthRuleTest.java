package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUsePolicySummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RightOfUsePolicySummaryLengthRule rule = new RightOfUsePolicySummaryLengthRule(64);
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("x", "y");
        item.setSummary("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
