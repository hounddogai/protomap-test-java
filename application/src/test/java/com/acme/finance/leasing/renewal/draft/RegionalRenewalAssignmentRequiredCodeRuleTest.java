package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRenewalAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalRenewalAssignmentRequiredCodeRule rule = new RegionalRenewalAssignmentRequiredCodeRule("regional renewal assignment needs this field");
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
