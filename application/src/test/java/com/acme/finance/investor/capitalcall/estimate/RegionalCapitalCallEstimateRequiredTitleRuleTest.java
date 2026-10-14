package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallEstimateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalCapitalCallEstimateRequiredTitleRule rule = new RegionalCapitalCallEstimateRequiredTitleRule("regional capital call estimate needs a value");
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
