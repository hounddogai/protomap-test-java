package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTemplateNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryTemplateNoticeCodeLengthRule rule = new PrimaryTemplateNoticeCodeLengthRule(64);
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
