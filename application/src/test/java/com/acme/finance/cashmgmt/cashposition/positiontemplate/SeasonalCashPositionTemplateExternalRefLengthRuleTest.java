package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCashPositionTemplateExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        SeasonalCashPositionTemplateExternalRefLengthRule rule = new SeasonalCashPositionTemplateExternalRefLengthRule(255);
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("x", "y");
        item.setExternalRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
