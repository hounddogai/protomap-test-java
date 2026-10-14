package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationManifestExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        ValidationManifestExpiresAtRangeRule rule = new ValidationManifestExpiresAtRangeRule(1000, 3600);
        ValidationManifest item = ValidationManifests.newValidationManifest("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
