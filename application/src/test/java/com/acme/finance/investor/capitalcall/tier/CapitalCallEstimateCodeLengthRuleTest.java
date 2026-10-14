package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallEstimateCodeLengthRule rule = new CapitalCallEstimateCodeLengthRule(32);
        CapitalCallEstimate item = CapitalCallEstimates.newCapitalCallEstimate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
