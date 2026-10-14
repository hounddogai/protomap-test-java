package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallEstimateCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        RegionalCapitalCallEstimateCostRangeRule rule = new RegionalCapitalCallEstimateCostRangeRule(9.2, 1517.8);
        RegionalCapitalCallEstimate item = RegionalCapitalCallEstimates.newRegionalCapitalCallEstimate("x", "y");
        item.setCost(1519.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
