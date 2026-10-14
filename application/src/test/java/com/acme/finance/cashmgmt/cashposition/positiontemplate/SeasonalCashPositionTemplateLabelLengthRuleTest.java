package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCashPositionTemplateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SeasonalCashPositionTemplateLabelLengthRule rule = new SeasonalCashPositionTemplateLabelLengthRule(32);
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
