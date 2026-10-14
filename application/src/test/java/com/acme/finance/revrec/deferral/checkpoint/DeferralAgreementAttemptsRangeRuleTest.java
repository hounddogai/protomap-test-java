package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAgreementAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        DeferralAgreementAttemptsRangeRule rule = new DeferralAgreementAttemptsRangeRule(16, 86400);
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("x", "y");
        item.setAttempts(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
