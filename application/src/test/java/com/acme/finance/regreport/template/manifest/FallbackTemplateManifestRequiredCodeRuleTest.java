package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTemplateManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackTemplateManifestRequiredCodeRule rule = new FallbackTemplateManifestRequiredCodeRule("fallback template manifest needs a value");
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
