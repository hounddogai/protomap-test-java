package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFundTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingFundTierRequiredCodeRule rule = new RollingFundTierRequiredCodeRule("rolling fund tier needs this field");
        RollingFundTier item = RollingFundTiers.newRollingFundTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
