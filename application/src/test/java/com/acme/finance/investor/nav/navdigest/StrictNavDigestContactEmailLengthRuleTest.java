package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictNavDigestContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        StrictNavDigestContactEmailLengthRule rule = new StrictNavDigestContactEmailLengthRule(32);
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("x", "y");
        item.setContactEmail("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
