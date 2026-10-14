package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAssignmentCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        RemeasurementAssignmentCapacityRangeRule rule = new RemeasurementAssignmentCapacityRangeRule(16, 3600);
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
