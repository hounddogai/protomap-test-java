package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseManifestMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RightOfUseManifestMinimumRangeRule rule = new RightOfUseManifestMinimumRangeRule(0.7, 1730.8);
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("x", "y");
        item.setMinimum(1732.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
