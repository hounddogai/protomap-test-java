package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateProfileLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        TemplateProfileLimitRangeRule rule = new TemplateProfileLimitRangeRule(32, 1000);
        TemplateProfile item = TemplateProfiles.newTemplateProfile("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
