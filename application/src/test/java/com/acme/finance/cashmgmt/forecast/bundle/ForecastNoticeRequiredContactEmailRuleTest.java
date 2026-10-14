package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastNoticeRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ForecastNoticeRequiredContactEmailRule rule = new ForecastNoticeRequiredContactEmailRule("forecast notice needs this field");
        ForecastNotice item = ForecastNotices.newForecastNotice("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
