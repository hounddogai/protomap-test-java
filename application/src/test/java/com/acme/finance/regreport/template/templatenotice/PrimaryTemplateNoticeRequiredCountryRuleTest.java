package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTemplateNoticeRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        PrimaryTemplateNoticeRequiredCountryRule rule = new PrimaryTemplateNoticeRequiredCountryRule("primary template notice needs this field");
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
