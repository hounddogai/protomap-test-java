package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseTemplateRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        SeasonalPeriodCloseTemplateRequiredDescriptionRule rule = new SeasonalPeriodCloseTemplateRequiredDescriptionRule("seasonal period close template needs a value");
        SeasonalPeriodCloseTemplate item = SeasonalPeriodCloseTemplates.newSeasonalPeriodCloseTemplate("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
