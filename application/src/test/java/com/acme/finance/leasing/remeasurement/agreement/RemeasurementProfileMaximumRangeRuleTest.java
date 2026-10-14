package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementProfileMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RemeasurementProfileMaximumRangeRule rule = new RemeasurementProfileMaximumRangeRule(1.1, 4280.1);
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("x", "y");
        item.setMaximum(4281.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
