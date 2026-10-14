package com.acme.finance.leasing.remeasurement.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementSlotExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        RemeasurementSlotExposureRangeRule rule = new RemeasurementSlotExposureRangeRule(2.3, 4491.7);
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("x", "y");
        item.setExposure(4493.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
