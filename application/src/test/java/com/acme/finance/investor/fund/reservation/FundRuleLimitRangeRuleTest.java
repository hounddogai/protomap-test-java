package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundRuleLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        FundRuleLimitRangeRule rule = new FundRuleLimitRangeRule(16, 1000);
        FundRule item = FundRules.newFundRule("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
