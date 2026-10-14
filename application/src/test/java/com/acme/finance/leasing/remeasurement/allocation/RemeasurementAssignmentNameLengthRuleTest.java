package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementAssignmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RemeasurementAssignmentNameLengthRule rule = new RemeasurementAssignmentNameLengthRule(120);
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
