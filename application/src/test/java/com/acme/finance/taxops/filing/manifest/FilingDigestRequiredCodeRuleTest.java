package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingDigestRequiredCodeRule rule = new FilingDigestRequiredCodeRule("filing digest needs a value");
        FilingDigest item = FilingDigests.newFilingDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
