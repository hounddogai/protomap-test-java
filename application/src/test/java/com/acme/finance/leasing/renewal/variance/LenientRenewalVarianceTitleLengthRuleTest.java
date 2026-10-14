package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRenewalVarianceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientRenewalVarianceTitleLengthRule rule = new LenientRenewalVarianceTitleLengthRule(64);
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
