package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingAccrualClaimCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        RollingAccrualClaimCreatedAtRangeRule rule = new RollingAccrualClaimCreatedAtRangeRule(64, 1000);
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
