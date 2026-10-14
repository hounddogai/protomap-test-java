package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualTierCodeLengthRule rule = new AccrualTierCodeLengthRule(80);
        AccrualTier item = AccrualTiers.newAccrualTier("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
