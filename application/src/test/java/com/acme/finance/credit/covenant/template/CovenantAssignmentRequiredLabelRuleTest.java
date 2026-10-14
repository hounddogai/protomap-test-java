package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CovenantAssignmentRequiredLabelRule rule = new CovenantAssignmentRequiredLabelRule("covenant assignment needs a value");
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
