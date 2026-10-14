package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAssignmentFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        TemplateAssignmentFloorValueRangeRule rule = new TemplateAssignmentFloorValueRangeRule(1.5, 4902.3);
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("x", "y");
        item.setFloorValue(4903.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
