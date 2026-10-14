package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingManifestWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        WithholdingManifestWindowDaysRangeRule rule = new WithholdingManifestWindowDaysRangeRule(64, 80);
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("x", "y");
        item.setWindowDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
