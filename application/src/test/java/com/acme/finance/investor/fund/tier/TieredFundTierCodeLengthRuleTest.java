package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFundTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredFundTierCodeLengthRule rule = new TieredFundTierCodeLengthRule(120);
        TieredFundTier item = TieredFundTiers.newTieredFundTier("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
