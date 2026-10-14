package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTemplateNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryTemplateNoticeRequiredCodeRule rule = new PrimaryTemplateNoticeRequiredCodeRule("primary template notice needs a value");
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
