package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAssignmentRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        TemplateAssignmentRequiredLocaleRule rule = new TemplateAssignmentRequiredLocaleRule("template assignment needs an entry");
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
