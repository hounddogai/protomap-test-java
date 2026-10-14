package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledRenewalAssignmentRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ScheduledRenewalAssignmentRequiredCounterpartyRule rule = new ScheduledRenewalAssignmentRequiredCounterpartyRule("scheduled renewal assignment needs this field");
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
