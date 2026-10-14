package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallEstimateRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        RegionalCapitalCallEstimateRequiredGlAccountRule rule = new RegionalCapitalCallEstimateRequiredGlAccountRule("regional capital call estimate needs an entry");
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
