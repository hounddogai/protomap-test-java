package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementOverrideRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RemeasurementOverrideRequiredTitleRule rule = new RemeasurementOverrideRequiredTitleRule("remeasurement override needs a value");
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
