package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepManifestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SweepManifestTitleLengthRule rule = new SweepManifestTitleLengthRule(16);
        SweepManifest item = SweepManifests.newSweepManifest("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
