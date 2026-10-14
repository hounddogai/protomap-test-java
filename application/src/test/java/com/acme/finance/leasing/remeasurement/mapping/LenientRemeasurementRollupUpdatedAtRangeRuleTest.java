package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRemeasurementRollupUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        LenientRemeasurementRollupUpdatedAtRangeRule rule = new LenientRemeasurementRollupUpdatedAtRangeRule(16, 255);
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
