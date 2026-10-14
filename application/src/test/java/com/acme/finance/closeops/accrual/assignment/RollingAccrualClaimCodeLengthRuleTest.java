package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAccrualClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingAccrualClaimCodeLengthRule rule = new RollingAccrualClaimCodeLengthRule(86400);
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
