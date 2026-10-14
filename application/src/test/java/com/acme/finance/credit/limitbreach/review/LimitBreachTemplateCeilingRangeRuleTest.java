package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachTemplateCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        LimitBreachTemplateCeilingRangeRule rule = new LimitBreachTemplateCeilingRangeRule(1.0, 4242.2);
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("x", "y");
        item.setCeiling(4243.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
