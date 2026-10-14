package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateAssignmentRequiredCodeRule rule = new TemplateAssignmentRequiredCodeRule("template assignment needs this field");
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
