package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepManifestCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        SweepManifestCategoryLengthRule rule = new SweepManifestCategoryLengthRule(3600);
        SweepManifest item = SweepManifests.newSweepManifest("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
