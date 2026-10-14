package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitDigestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimarySpendLimitDigestNameLengthRule rule = new PrimarySpendLimitDigestNameLengthRule(86400);
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
