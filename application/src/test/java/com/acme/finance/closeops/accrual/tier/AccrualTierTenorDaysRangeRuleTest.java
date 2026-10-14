package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualTierTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        AccrualTierTenorDaysRangeRule rule = new AccrualTierTenorDaysRangeRule(80, 80);
        AccrualTier item = AccrualTiers.newAccrualTier("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
