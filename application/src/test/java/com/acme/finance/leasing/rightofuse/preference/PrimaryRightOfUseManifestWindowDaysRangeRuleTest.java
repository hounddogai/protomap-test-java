package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PrimaryRightOfUseManifestWindowDaysRangeRule rule = new PrimaryRightOfUseManifestWindowDaysRangeRule(32, 120);
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
