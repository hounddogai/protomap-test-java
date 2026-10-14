package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCapitalCallTierExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        CappedCapitalCallTierExpiresAtRangeRule rule = new CappedCapitalCallTierExpiresAtRangeRule(255, 86400);
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
