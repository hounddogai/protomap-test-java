package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualDigestCodeLengthRule rule = new AccrualDigestCodeLengthRule(16);
        AccrualDigest item = AccrualDigests.newAccrualDigest("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
