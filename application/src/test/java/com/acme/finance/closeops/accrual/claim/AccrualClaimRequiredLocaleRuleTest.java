package com.acme.finance.closeops.accrual.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualClaimRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        AccrualClaimRequiredLocaleRule rule = new AccrualClaimRequiredLocaleRule("accrual claim needs an entry");
        AccrualClaim item = AccrualClaims.newAccrualClaim("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
