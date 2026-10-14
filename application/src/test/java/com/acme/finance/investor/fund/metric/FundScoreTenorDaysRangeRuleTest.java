package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundScoreTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        FundScoreTenorDaysRangeRule rule = new FundScoreTenorDaysRangeRule(255, 255);
        FundScore item = FundScores.newFundScore("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
