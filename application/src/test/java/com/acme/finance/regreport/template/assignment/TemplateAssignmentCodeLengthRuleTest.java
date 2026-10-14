package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateAssignmentCodeLengthRule rule = new TemplateAssignmentCodeLengthRule(120);
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
