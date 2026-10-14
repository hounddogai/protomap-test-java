package com.acme.finance.leasing.remeasurement.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementSlotDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        RemeasurementSlotDurationMinutesRangeRule rule = new RemeasurementSlotDurationMinutesRangeRule(80, 80);
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
