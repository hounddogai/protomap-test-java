package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTemplateManifestRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        FallbackTemplateManifestRequiredSummaryRule rule = new FallbackTemplateManifestRequiredSummaryRule("fallback template manifest needs a value");
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
