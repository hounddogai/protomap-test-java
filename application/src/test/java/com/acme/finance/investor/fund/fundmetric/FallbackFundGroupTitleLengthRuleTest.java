package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackFundGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FallbackFundGroupTitleLengthRule rule = new FallbackFundGroupTitleLengthRule(255);
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
