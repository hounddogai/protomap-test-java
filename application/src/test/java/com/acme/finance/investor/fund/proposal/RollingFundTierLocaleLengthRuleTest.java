package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFundTierLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        RollingFundTierLocaleLengthRule rule = new RollingFundTierLocaleLengthRule(86400);
        RollingFundTier item = RollingFundTiers.newRollingFundTier("x", "y");
        item.setLocale("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
