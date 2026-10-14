package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFundTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredFundTierRequiredCodeRule rule = new TieredFundTierRequiredCodeRule("tiered fund tier needs this field");
        TieredFundTier item = TieredFundTiers.newTieredFundTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
