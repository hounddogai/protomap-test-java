package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAssignmentRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        AllocationAssignmentRequiredDescriptionRule rule = new AllocationAssignmentRequiredDescriptionRule("allocation assignment needs a value");
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
