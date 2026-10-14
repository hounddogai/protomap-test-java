package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PrimaryRightOfUseManifestGraceDaysRangeRule rule = new PrimaryRightOfUseManifestGraceDaysRangeRule(16, 3600);
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
