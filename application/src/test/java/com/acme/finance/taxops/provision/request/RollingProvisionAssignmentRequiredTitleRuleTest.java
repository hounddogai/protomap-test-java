package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingProvisionAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingProvisionAssignmentRequiredTitleRule rule = new RollingProvisionAssignmentRequiredTitleRule("rolling provision assignment needs a value");
        RollingProvisionAssignment item = RollingProvisionAssignments.newRollingProvisionAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
