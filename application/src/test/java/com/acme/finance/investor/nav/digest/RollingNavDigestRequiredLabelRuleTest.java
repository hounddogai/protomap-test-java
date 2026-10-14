package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingNavDigestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingNavDigestRequiredLabelRule rule = new RollingNavDigestRequiredLabelRule("rolling nav digest needs a value");
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
