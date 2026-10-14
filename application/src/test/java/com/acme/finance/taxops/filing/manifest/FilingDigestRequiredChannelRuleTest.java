package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingDigestRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        FilingDigestRequiredChannelRule rule = new FilingDigestRequiredChannelRule("filing digest needs a value");
        FilingDigest item = FilingDigests.newFilingDigest("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
