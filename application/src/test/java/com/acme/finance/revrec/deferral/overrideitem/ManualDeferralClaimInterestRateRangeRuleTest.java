package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDeferralClaimInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ManualDeferralClaimInterestRateRangeRule rule = new ManualDeferralClaimInterestRateRangeRule(9.1, 5001.0);
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("x", "y");
        item.setInterestRate(5002.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
