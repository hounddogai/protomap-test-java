package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundBaselineAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        FundBaselineAmountRangeRule rule = new FundBaselineAmountRangeRule(6.1, 3530.9);
        FundBaseline item = FundBaselines.newFundBaseline("x", "y");
        item.setAmount(3532.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
