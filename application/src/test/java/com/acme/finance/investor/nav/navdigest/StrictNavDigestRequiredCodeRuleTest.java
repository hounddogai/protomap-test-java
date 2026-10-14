package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictNavDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictNavDigestRequiredCodeRule rule = new StrictNavDigestRequiredCodeRule("strict nav digest needs an entry");
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
