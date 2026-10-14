package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackSpendLimitDigestUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        FallbackSpendLimitDigestUnitLengthRule rule = new FallbackSpendLimitDigestUnitLengthRule(86400);
        FallbackSpendLimitDigest item = FallbackSpendLimitDigests.newFallbackSpendLimitDigest("x", "y");
        item.setUnit("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
