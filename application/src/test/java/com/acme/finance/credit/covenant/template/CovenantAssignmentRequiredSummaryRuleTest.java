package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAssignmentRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CovenantAssignmentRequiredSummaryRule rule = new CovenantAssignmentRequiredSummaryRule("covenant assignment needs this field");
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
