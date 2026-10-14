package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAssignmentLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        TemplateAssignmentLocaleLengthRule rule = new TemplateAssignmentLocaleLengthRule(16);
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("x", "y");
        item.setLocale("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
