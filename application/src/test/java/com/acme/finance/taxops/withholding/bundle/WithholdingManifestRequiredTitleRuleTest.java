package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WithholdingManifestRequiredTitleRule rule = new WithholdingManifestRequiredTitleRule("withholding manifest needs a value");
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
