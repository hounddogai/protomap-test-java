package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallEstimateGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        RegionalCapitalCallEstimateGlAccountLengthRule rule = new RegionalCapitalCallEstimateGlAccountLengthRule(80);
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
