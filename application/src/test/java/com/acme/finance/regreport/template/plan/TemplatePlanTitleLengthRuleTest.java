package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePlanTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TemplatePlanTitleLengthRule rule = new TemplatePlanTitleLengthRule(120);
        TemplatePlan item = TemplatePlans.newTemplatePlan("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
