package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCapitalCallEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingCapitalCallEstimateCodeLengthRule rule = new PendingCapitalCallEstimateCodeLengthRule(32);
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
