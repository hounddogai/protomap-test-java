package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNavDigestEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        RollingNavDigestEntityCodeLengthRule rule = new RollingNavDigestEntityCodeLengthRule(86400);
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("x", "y");
        item.setEntityCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
