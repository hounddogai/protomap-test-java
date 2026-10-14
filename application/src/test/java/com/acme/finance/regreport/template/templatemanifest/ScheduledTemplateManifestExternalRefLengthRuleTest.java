package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTemplateManifestExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ScheduledTemplateManifestExternalRefLengthRule rule = new ScheduledTemplateManifestExternalRefLengthRule(80);
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("x", "y");
        item.setExternalRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
