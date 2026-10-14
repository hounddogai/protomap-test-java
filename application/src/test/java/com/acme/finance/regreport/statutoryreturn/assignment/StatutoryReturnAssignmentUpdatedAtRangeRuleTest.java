package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnAssignmentUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        StatutoryReturnAssignmentUpdatedAtRangeRule rule = new StatutoryReturnAssignmentUpdatedAtRangeRule(64, 1000);
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
