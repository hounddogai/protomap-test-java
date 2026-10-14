package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitDigestRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        SpendLimitDigestRequiredLocaleRule rule = new SpendLimitDigestRequiredLocaleRule("spend limit digest needs this field");
        SpendLimitDigest item = SpendLimitDigests.newSpendLimitDigest("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
