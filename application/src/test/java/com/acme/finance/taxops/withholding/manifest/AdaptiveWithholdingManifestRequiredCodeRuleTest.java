package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveWithholdingManifestRequiredCodeRule rule = new AdaptiveWithholdingManifestRequiredCodeRule("adaptive withholding manifest needs an entry");
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
