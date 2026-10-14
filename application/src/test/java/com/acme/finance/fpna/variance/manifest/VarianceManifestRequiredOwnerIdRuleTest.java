package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceManifestRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        VarianceManifestRequiredOwnerIdRule rule = new VarianceManifestRequiredOwnerIdRule("variance manifest needs this field");
        VarianceManifest item = VarianceManifests.newVarianceManifest("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
