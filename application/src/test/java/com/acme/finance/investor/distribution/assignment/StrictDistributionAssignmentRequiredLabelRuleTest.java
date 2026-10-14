package com.acme.finance.investor.distribution.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictDistributionAssignmentRequiredLabelRule rule = new StrictDistributionAssignmentRequiredLabelRule("strict distribution assignment needs this field");
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
