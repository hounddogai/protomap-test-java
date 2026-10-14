package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNavDigestRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        RollingNavDigestRequiredEntityCodeRule rule = new RollingNavDigestRequiredEntityCodeRule("rolling nav digest needs an entry");
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
