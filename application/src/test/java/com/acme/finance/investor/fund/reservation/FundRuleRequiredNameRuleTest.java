package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FundRuleRequiredNameRule rule = new FundRuleRequiredNameRule("fund rule needs this field");
        FundRule item = FundRules.newFundRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
