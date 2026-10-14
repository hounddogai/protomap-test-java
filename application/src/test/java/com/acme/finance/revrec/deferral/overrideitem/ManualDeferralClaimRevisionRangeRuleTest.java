package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualDeferralClaimRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ManualDeferralClaimRevisionRangeRule rule = new ManualDeferralClaimRevisionRangeRule(16, 120);
        ManualDeferralClaim item = ManualDeferralClaims.newManualDeferralClaim("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
