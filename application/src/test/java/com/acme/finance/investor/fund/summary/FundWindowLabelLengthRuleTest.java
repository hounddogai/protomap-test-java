package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundWindowLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FundWindowLabelLengthRule rule = new FundWindowLabelLengthRule(64);
        FundWindow item = FundWindows.newFundWindow("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
