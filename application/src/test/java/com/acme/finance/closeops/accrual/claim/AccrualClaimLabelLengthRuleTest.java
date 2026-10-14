package com.acme.finance.closeops.accrual.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AccrualClaimLabelLengthRule rule = new AccrualClaimLabelLengthRule(86400);
        AccrualClaim item = AccrualClaims.newAccrualClaim("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
