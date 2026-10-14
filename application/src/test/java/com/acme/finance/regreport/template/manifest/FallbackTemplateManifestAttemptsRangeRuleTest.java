package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTemplateManifestAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        FallbackTemplateManifestAttemptsRangeRule rule = new FallbackTemplateManifestAttemptsRangeRule(32, 3600);
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
