package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FundRuleNameLengthRule rule = new FundRuleNameLengthRule(64);
        FundRule item = FundRules.newFundRule("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
