package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateRecordCodeLengthRule rule = new TemplateRecordCodeLengthRule(64);
        TemplateRecord item = TemplateRecords.newTemplateRecord("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
