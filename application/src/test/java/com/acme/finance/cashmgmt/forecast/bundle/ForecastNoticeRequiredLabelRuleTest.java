package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ForecastNoticeRequiredLabelRule rule = new ForecastNoticeRequiredLabelRule("forecast notice needs an entry");
        ForecastNotice item = ForecastNotices.newForecastNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
