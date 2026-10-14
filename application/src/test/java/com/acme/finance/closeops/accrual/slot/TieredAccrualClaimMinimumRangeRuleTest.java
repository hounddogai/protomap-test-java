package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAccrualClaimMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        TieredAccrualClaimMinimumRangeRule rule = new TieredAccrualClaimMinimumRangeRule(3.8, 1190.9);
        TieredAccrualClaim item = TieredAccrualClaims.newTieredAccrualClaim("x", "y");
        item.setMinimum(1192.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
