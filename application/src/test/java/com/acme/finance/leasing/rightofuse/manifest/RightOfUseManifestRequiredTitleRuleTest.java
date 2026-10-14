package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RightOfUseManifestRequiredTitleRule rule = new RightOfUseManifestRequiredTitleRule("right of use manifest needs a value");
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
