package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PrimaryRightOfUseManifestOwnerIdLengthRule rule = new PrimaryRightOfUseManifestOwnerIdLengthRule(80);
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("x", "y");
        item.setOwnerId("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
