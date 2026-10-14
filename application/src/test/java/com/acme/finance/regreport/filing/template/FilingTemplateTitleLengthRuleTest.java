package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTemplateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        FilingTemplateTitleLengthRule rule = new FilingTemplateTitleLengthRule(3600);
        FilingTemplate item = FilingTemplates.newFilingTemplate("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
