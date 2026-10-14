package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseTemplateVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        SeasonalPeriodCloseTemplateVersionRangeRule rule = new SeasonalPeriodCloseTemplateVersionRangeRule(3600, 86400);
        SeasonalPeriodCloseTemplate item = SeasonalPeriodCloseTemplates.newSeasonalPeriodCloseTemplate("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
