package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAccrualDigestMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        LenientAccrualDigestMinimumRangeRule rule = new LenientAccrualDigestMinimumRangeRule(3.6, 4992.8);
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("x", "y");
        item.setMinimum(4994.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
