package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCapitalCallEstimateSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        PendingCapitalCallEstimateSummaryLengthRule rule = new PendingCapitalCallEstimateSummaryLengthRule(86400);
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("x", "y");
        item.setSummary("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
