package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFundTierFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        TieredFundTierFiscalPeriodLengthRule rule = new TieredFundTierFiscalPeriodLengthRule(255);
        TieredFundTier item = TieredFundTiers.newTieredFundTier("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
