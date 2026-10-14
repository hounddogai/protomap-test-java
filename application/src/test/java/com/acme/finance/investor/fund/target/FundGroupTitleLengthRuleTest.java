package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FundGroupTitleLengthRule rule = new FundGroupTitleLengthRule(64);
        FundGroup item = FundGroups.newFundGroup("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
