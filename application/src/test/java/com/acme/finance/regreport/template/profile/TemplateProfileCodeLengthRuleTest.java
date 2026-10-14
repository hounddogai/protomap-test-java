package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateProfileCodeLengthRule rule = new TemplateProfileCodeLengthRule(3600);
        TemplateProfile item = TemplateProfiles.newTemplateProfile("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
