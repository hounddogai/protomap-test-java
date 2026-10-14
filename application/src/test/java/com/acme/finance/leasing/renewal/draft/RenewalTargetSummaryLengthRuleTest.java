package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalTargetSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RenewalTargetSummaryLengthRule rule = new RenewalTargetSummaryLengthRule(64);
        RenewalTarget item = RenewalTargets.newRenewalTarget("x", "y");
        item.setSummary("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
