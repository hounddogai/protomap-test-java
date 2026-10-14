package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRenewalAssignmentFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        ScheduledRenewalAssignmentFloorValueRangeRule rule = new ScheduledRenewalAssignmentFloorValueRangeRule(4.9, 4329.4);
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("x", "y");
        item.setFloorValue(4330.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
