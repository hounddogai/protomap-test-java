package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateProfileVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        TemplateProfileVersionRangeRule rule = new TemplateProfileVersionRangeRule(80, 3600);
        TemplateProfile item = TemplateProfiles.newTemplateProfile("x", "y");
        item.setVersion(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
