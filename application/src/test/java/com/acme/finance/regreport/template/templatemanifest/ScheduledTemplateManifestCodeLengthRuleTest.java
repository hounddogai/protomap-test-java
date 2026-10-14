package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTemplateManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledTemplateManifestCodeLengthRule rule = new ScheduledTemplateManifestCodeLengthRule(3600);
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
