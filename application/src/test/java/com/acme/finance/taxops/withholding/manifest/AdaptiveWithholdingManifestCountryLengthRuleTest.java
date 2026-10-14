package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        AdaptiveWithholdingManifestCountryLengthRule rule = new AdaptiveWithholdingManifestCountryLengthRule(1000);
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
