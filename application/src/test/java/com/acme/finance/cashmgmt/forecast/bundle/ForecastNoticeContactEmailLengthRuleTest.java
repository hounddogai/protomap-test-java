package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastNoticeContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        ForecastNoticeContactEmailLengthRule rule = new ForecastNoticeContactEmailLengthRule(64);
        ForecastNotice item = ForecastNotices.newForecastNotice("x", "y");
        item.setContactEmail("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
