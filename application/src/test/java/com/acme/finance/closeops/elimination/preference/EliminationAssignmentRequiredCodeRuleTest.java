package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationAssignmentRequiredCodeRule rule = new EliminationAssignmentRequiredCodeRule("elimination assignment needs this field");
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
