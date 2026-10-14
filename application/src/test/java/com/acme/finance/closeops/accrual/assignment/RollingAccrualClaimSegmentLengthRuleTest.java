package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAccrualClaimSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        RollingAccrualClaimSegmentLengthRule rule = new RollingAccrualClaimSegmentLengthRule(32);
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("x", "y");
        item.setSegment("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
