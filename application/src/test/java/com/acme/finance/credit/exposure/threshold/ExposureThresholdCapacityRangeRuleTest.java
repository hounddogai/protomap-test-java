package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureThresholdCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ExposureThresholdCapacityRangeRule rule = new ExposureThresholdCapacityRangeRule(1000, 3600);
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
