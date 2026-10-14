package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        EliminationAssignmentRequiredTitleRule rule = new EliminationAssignmentRequiredTitleRule("elimination assignment needs an entry");
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
