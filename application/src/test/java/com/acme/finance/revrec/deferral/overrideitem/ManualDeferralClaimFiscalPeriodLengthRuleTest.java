package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualDeferralClaimFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        ManualDeferralClaimFiscalPeriodLengthRule rule = new ManualDeferralClaimFiscalPeriodLengthRule(64);
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("x", "y");
        item.setFiscalPeriod("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
