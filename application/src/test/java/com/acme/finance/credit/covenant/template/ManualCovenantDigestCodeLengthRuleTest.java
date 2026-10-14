package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCovenantDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ManualCovenantDigestCodeLengthRule rule = new ManualCovenantDigestCodeLengthRule(32);
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
