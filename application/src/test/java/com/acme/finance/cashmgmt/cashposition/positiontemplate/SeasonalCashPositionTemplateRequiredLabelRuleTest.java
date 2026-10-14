package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCashPositionTemplateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalCashPositionTemplateRequiredLabelRule rule = new SeasonalCashPositionTemplateRequiredLabelRule("seasonal cash position template needs a value");
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
