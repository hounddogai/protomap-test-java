package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RemeasurementProfileRequiredLabelRule rule = new RemeasurementProfileRequiredLabelRule("remeasurement profile needs an entry");
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
