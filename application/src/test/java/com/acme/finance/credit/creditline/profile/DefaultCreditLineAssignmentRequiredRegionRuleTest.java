package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCreditLineAssignmentRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        DefaultCreditLineAssignmentRequiredRegionRule rule = new DefaultCreditLineAssignmentRequiredRegionRule("default credit line assignment needs an entry");
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
