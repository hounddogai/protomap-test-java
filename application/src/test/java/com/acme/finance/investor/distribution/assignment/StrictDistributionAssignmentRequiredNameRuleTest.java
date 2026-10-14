package com.acme.finance.investor.distribution.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionAssignmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StrictDistributionAssignmentRequiredNameRule rule = new StrictDistributionAssignmentRequiredNameRule("strict distribution assignment needs a value");
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
