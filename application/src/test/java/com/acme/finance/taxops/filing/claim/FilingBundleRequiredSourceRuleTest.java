package com.acme.finance.taxops.filing.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBundleRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        FilingBundleRequiredSourceRule rule = new FilingBundleRequiredSourceRule("filing bundle needs an entry");
        FilingBundle item = FilingBundles.newFilingBundle("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
