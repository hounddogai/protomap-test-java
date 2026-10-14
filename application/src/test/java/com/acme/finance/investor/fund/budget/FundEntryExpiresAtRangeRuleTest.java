package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundEntryExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        FundEntryExpiresAtRangeRule rule = new FundEntryExpiresAtRangeRule(255, 1000);
        FundEntry item = FundEntries.newFundEntry("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
