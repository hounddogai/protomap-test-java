package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachTemplateVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LimitBreachTemplateVersionRangeRule rule = new LimitBreachTemplateVersionRangeRule(32, 86400);
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
