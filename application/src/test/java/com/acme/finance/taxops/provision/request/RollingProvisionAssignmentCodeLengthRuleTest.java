package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingProvisionAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingProvisionAssignmentCodeLengthRule rule = new RollingProvisionAssignmentCodeLengthRule(1000);
        RollingProvisionAssignment item = RollingProvisionAssignments.newRollingProvisionAssignment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
