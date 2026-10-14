package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryRightOfUseManifestRequiredTitleRule rule = new PrimaryRightOfUseManifestRequiredTitleRule("primary right of use manifest needs an entry");
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
