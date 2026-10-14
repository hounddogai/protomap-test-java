package com.acme.finance.leasing.remeasurement.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementScheduleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedRemeasurementScheduleTitleLengthRule rule = new CappedRemeasurementScheduleTitleLengthRule(80);
        CappedRemeasurementSchedule item = CappedRemeasurementSchedules.newCappedRemeasurementSchedule("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
