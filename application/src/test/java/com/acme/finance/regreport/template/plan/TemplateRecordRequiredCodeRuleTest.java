package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateRecordRequiredCodeRule rule = new TemplateRecordRequiredCodeRule("template record needs this field");
        TemplateRecord item = TemplateRecords.newTemplateRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
