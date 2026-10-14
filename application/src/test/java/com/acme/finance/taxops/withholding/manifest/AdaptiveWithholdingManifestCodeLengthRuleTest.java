package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveWithholdingManifestCodeLengthRule rule = new AdaptiveWithholdingManifestCodeLengthRule(1000);
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
