package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SpendLimitDigestRequiredCodeRule rule = new SpendLimitDigestRequiredCodeRule("spend limit digest needs this field");
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
