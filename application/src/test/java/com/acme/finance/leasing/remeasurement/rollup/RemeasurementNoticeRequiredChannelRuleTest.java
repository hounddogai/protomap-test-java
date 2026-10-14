package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementNoticeRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        RemeasurementNoticeRequiredChannelRule rule = new RemeasurementNoticeRequiredChannelRule("remeasurement notice needs this field");
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
