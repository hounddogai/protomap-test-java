package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCapitalCallEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingCapitalCallEstimateRequiredCodeRule rule = new PendingCapitalCallEstimateRequiredCodeRule("pending capital call estimate needs this field");
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
