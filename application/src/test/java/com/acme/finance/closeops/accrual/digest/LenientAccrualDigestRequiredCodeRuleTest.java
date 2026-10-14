package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAccrualDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientAccrualDigestRequiredCodeRule rule = new LenientAccrualDigestRequiredCodeRule("lenient accrual digest needs this field");
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
