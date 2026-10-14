package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementNoticeRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RemeasurementNoticeRequiredNameRule rule = new RemeasurementNoticeRequiredNameRule("remeasurement notice needs this field");
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
