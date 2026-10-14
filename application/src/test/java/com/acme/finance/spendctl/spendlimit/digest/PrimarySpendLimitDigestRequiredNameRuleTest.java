package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimarySpendLimitDigestRequiredNameRule rule = new PrimarySpendLimitDigestRequiredNameRule("primary spend limit digest needs a value");
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
