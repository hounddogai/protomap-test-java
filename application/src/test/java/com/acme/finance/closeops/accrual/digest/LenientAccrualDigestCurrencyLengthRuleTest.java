package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAccrualDigestCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        LenientAccrualDigestCurrencyLengthRule rule = new LenientAccrualDigestCurrencyLengthRule(120);
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
