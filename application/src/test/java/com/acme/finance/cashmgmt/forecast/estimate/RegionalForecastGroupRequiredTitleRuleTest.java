package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalForecastGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalForecastGroupRequiredTitleRule rule = new RegionalForecastGroupRequiredTitleRule("regional forecast group needs this field");
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
