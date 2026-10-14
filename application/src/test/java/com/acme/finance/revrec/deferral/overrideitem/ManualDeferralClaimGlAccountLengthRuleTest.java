package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDeferralClaimGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ManualDeferralClaimGlAccountLengthRule rule = new ManualDeferralClaimGlAccountLengthRule(86400);
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
