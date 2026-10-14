package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPoolManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyPoolManifestRequiredCodeRule rule = new LegacyPoolManifestRequiredCodeRule("legacy pool manifest needs an entry");
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
