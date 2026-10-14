package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RemeasurementNoticeCodeLengthRule rule = new RemeasurementNoticeCodeLengthRule(120);
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
