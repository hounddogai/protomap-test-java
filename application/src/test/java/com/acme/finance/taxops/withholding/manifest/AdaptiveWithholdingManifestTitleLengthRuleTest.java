package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AdaptiveWithholdingManifestTitleLengthRule rule = new AdaptiveWithholdingManifestTitleLengthRule(32);
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
