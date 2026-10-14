package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastNoticeCodeLengthRule rule = new ForecastNoticeCodeLengthRule(80);
        ForecastNotice item = ForecastNotices.newForecastNotice("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
