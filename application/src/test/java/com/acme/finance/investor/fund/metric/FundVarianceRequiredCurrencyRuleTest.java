package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundVarianceRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        FundVarianceRequiredCurrencyRule rule = new FundVarianceRequiredCurrencyRule("fund variance needs an entry");
        FundVariance item = FundVariances.newFundVariance("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
