package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTemplateManifestOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ScheduledTemplateManifestOwnerIdLengthRule rule = new ScheduledTemplateManifestOwnerIdLengthRule(3600);
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
