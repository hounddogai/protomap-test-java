package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledForecastGroupRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ScheduledForecastGroupRequiredLocaleRule rule = new ScheduledForecastGroupRequiredLocaleRule("scheduled forecast group needs a value");
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
