package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingManifestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WithholdingManifestTitleLengthRule rule = new WithholdingManifestTitleLengthRule(32);
        WithholdingManifest item = WithholdingManifests.newWithholdingManifest("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
