package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FundBaselineCodeLengthRule rule = new FundBaselineCodeLengthRule(1000);
        FundBaseline item = FundBaselines.newFundBaseline("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
