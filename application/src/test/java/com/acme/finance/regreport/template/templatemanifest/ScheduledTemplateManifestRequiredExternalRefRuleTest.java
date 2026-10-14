package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTemplateManifestRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ScheduledTemplateManifestRequiredExternalRefRule rule = new ScheduledTemplateManifestRequiredExternalRefRule("scheduled template manifest needs this field");
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
