package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementProfilePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        RemeasurementProfilePriorityRangeRule rule = new RemeasurementProfilePriorityRangeRule(16, 64);
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("x", "y");
        item.setPriority(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
