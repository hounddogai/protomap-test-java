package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictNavDigestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictNavDigestLabelLengthRule rule = new StrictNavDigestLabelLengthRule(16);
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
