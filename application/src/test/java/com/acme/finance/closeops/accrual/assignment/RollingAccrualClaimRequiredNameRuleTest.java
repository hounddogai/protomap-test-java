package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingAccrualClaimRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingAccrualClaimRequiredNameRule rule = new RollingAccrualClaimRequiredNameRule("rolling accrual claim needs this field");
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
