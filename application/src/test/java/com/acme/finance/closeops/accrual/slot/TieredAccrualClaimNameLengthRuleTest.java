package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredAccrualClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredAccrualClaimNameLengthRule rule = new TieredAccrualClaimNameLengthRule(1000);
        TieredAccrualClaim item = TieredAccrualClaims.newTieredAccrualClaim("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
