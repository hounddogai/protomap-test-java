package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachTemplateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LimitBreachTemplateRequiredLabelRule rule = new LimitBreachTemplateRequiredLabelRule("limit breach template needs a value");
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
