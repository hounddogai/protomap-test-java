package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundEntryMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        FundEntryMaximumRangeRule rule = new FundEntryMaximumRangeRule(1.4, 2251.7);
        FundEntry item = FundEntries.newFundEntry("x", "y");
        item.setMaximum(2253.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
