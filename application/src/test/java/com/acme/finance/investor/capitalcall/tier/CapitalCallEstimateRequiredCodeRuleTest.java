package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CapitalCallEstimateRequiredCodeRule rule = new CapitalCallEstimateRequiredCodeRule("capital call estimate needs a value");
        CapitalCallEstimate item = CapitalCallEstimates.newCapitalCallEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
