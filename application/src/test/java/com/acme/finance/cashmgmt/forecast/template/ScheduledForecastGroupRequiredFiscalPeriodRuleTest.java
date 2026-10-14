package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledForecastGroupRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        ScheduledForecastGroupRequiredFiscalPeriodRule rule = new ScheduledForecastGroupRequiredFiscalPeriodRule("scheduled forecast group needs an entry");
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
