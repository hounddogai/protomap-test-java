package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitDigestCodeLengthRule rule = new SpendLimitDigestCodeLengthRule(86400);
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
