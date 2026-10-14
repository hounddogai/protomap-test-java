package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RemeasurementNoticeNameLengthRule rule = new RemeasurementNoticeNameLengthRule(64);
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
