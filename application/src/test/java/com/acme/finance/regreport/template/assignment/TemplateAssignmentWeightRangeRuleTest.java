package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAssignmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        TemplateAssignmentWeightRangeRule rule = new TemplateAssignmentWeightRangeRule(6.6, 1545.9);
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("x", "y");
        item.setWeight(1547.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
