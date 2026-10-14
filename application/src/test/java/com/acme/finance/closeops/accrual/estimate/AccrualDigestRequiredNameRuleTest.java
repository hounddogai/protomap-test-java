package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AccrualDigestRequiredNameRule rule = new AccrualDigestRequiredNameRule("accrual digest needs a value");
        AccrualDigest item = AccrualDigests.newAccrualDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
