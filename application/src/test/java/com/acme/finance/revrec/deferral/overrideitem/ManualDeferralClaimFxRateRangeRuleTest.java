package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDeferralClaimFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ManualDeferralClaimFxRateRangeRule rule = new ManualDeferralClaimFxRateRangeRule(0.8, 3668.0);
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("x", "y");
        item.setFxRate(3669.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
