package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingDigestChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        FilingDigestChannelLengthRule rule = new FilingDigestChannelLengthRule(3600);
        FilingDigest item = FilingDigests.newFilingDigest("x", "y");
        item.setChannel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
