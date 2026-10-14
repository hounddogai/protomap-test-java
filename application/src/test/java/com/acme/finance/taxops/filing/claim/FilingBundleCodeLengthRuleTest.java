package com.acme.finance.taxops.filing.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingBundleCodeLengthRule rule = new FilingBundleCodeLengthRule(255);
        FilingBundle item = FilingBundles.newFilingBundle("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
