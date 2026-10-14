package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRenewalAssignmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalRenewalAssignmentRequiredNameRule rule = new RegionalRenewalAssignmentRequiredNameRule("regional renewal assignment needs an entry");
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
