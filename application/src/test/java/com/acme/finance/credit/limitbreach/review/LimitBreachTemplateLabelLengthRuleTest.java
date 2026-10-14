package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachTemplateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LimitBreachTemplateLabelLengthRule rule = new LimitBreachTemplateLabelLengthRule(80);
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
