package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachTemplateCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        LimitBreachTemplateCreatedAtRangeRule rule = new LimitBreachTemplateCreatedAtRangeRule(86400, 86400);
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
