package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitRequestExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        SpendLimitRequestExpiresAtRangeRule rule = new SpendLimitRequestExpiresAtRangeRule(80, 120);
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("x", "y");
        item.setExpiresAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
