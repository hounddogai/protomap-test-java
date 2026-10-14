package com.acme.finance.investor.distribution.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictDistributionAssignmentRequiredCodeRule rule = new StrictDistributionAssignmentRequiredCodeRule("strict distribution assignment needs an entry");
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
