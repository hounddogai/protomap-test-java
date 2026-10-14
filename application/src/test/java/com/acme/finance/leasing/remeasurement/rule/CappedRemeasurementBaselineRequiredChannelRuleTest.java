package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedRemeasurementBaselineRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        CappedRemeasurementBaselineRequiredChannelRule rule = new CappedRemeasurementBaselineRequiredChannelRule("capped remeasurement baseline needs this field");
        CappedRemeasurementBaseline item = CappedRemeasurementBaselines.newCappedRemeasurementBaseline("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
