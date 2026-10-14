package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedLimitBreachTemplateRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        CappedLimitBreachTemplateRequiredSourceRule rule = new CappedLimitBreachTemplateRequiredSourceRule("capped limit breach template needs this field");
        CappedLimitBreachTemplate item = CappedLimitBreachTemplates.newCappedLimitBreachTemplate("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
