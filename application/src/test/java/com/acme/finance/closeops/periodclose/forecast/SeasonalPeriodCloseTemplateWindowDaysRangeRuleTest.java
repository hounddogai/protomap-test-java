package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseTemplateWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        SeasonalPeriodCloseTemplateWindowDaysRangeRule rule = new SeasonalPeriodCloseTemplateWindowDaysRangeRule(16, 120);
        SeasonalPeriodCloseTemplate item = SeasonalPeriodCloseTemplates.newSeasonalPeriodCloseTemplate("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
