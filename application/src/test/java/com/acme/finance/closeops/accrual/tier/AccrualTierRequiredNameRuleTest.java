package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AccrualTierRequiredNameRule rule = new AccrualTierRequiredNameRule("accrual tier needs an entry");
        AccrualTier item = AccrualTiers.newAccrualTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
