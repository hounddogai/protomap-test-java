package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TemplateRecordRequiredNameRule rule = new TemplateRecordRequiredNameRule("template record needs an entry");
        TemplateRecord item = TemplateRecords.newTemplateRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
