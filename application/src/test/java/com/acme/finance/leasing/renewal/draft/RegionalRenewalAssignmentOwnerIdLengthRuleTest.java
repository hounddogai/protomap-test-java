package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRenewalAssignmentOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        RegionalRenewalAssignmentOwnerIdLengthRule rule = new RegionalRenewalAssignmentOwnerIdLengthRule(3600);
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
