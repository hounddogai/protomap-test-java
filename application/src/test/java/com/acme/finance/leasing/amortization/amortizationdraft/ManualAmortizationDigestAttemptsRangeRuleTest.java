package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationDigestAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ManualAmortizationDigestAttemptsRangeRule rule = new ManualAmortizationDigestAttemptsRangeRule(32, 120);
        ManualAmortizationDigest item = ManualAmortizationDigests.newManualAmortizationDigest("x", "y");
        item.setAttempts(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
