package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ForecastNoticeRequiredCodeRule rule = new ForecastNoticeRequiredCodeRule("forecast notice needs a value");
        ForecastNotice item = ForecastNotices.newForecastNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
