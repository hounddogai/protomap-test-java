package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PeriodCloseAssignmentRequiredLabelRule rule = new PeriodCloseAssignmentRequiredLabelRule("period close assignment needs a value");
        PeriodCloseAssignment item = PeriodCloseAssignments.newPeriodCloseAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
