package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateRecordNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TemplateRecordNameLengthRule rule = new TemplateRecordNameLengthRule(1000);
        TemplateRecord item = TemplateRecords.newTemplateRecord("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
