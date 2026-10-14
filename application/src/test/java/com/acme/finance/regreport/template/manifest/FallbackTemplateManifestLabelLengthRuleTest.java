package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTemplateManifestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackTemplateManifestLabelLengthRule rule = new FallbackTemplateManifestLabelLengthRule(1000);
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
