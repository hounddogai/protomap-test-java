package com.acme.finance.taxops.filing.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingBundleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FilingBundleRequiredLabelRule rule = new FilingBundleRequiredLabelRule("filing bundle needs a value");
        FilingBundle item = FilingBundles.newFilingBundle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
