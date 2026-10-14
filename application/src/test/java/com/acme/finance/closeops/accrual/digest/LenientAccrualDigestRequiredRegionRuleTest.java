package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAccrualDigestRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        LenientAccrualDigestRequiredRegionRule rule = new LenientAccrualDigestRequiredRegionRule("lenient accrual digest needs an entry");
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
