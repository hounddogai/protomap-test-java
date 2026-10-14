package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCovenantDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualCovenantDigestRequiredCodeRule rule = new ManualCovenantDigestRequiredCodeRule("manual covenant digest needs this field");
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
