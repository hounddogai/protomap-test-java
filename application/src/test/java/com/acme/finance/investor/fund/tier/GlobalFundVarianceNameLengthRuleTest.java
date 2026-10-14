package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalFundVarianceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        GlobalFundVarianceNameLengthRule rule = new GlobalFundVarianceNameLengthRule(1000);
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
