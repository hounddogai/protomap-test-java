package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAccrualDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualAccrualDigestCodeLengthRule rule = new ManualAccrualDigestCodeLengthRule(80);
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
