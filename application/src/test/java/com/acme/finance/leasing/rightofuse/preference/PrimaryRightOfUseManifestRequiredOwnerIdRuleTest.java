package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PrimaryRightOfUseManifestRequiredOwnerIdRule rule = new PrimaryRightOfUseManifestRequiredOwnerIdRule("primary right of use manifest needs a value");
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
