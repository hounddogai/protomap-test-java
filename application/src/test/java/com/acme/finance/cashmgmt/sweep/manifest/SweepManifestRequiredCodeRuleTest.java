package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SweepManifestRequiredCodeRule rule = new SweepManifestRequiredCodeRule("sweep manifest needs an entry");
        SweepManifest item = SweepManifests.newSweepManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
