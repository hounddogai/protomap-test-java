package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLimitBreachTemplateValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        CappedLimitBreachTemplateValueDateRangeRule rule = new CappedLimitBreachTemplateValueDateRangeRule(80, 86400);
        CappedLimitBreachTemplate item = CappedLimitBreachTemplates.newCappedLimitBreachTemplate("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
