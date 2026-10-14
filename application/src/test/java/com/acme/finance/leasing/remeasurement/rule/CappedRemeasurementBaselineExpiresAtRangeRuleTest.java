package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRemeasurementBaselineExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        CappedRemeasurementBaselineExpiresAtRangeRule rule = new CappedRemeasurementBaselineExpiresAtRangeRule(32, 80);
        CappedRemeasurementBaseline item = CappedRemeasurementBaselines.newCappedRemeasurementBaseline("x", "y");
        item.setExpiresAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
