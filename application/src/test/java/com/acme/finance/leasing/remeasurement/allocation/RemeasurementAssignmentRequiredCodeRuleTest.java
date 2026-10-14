package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementAssignmentRequiredCodeRule rule = new RemeasurementAssignmentRequiredCodeRule("remeasurement assignment needs this field");
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
