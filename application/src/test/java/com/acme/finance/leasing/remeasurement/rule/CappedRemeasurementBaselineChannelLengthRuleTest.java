package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementBaselineChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        CappedRemeasurementBaselineChannelLengthRule rule = new CappedRemeasurementBaselineChannelLengthRule(64);
        CappedRemeasurementBaseline item = CappedRemeasurementBaselines.newCappedRemeasurementBaseline("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
