package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCapitalCallEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingCapitalCallEstimateTitleLengthRule rule = new PendingCapitalCallEstimateTitleLengthRule(255);
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
