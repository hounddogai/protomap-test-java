package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplatePlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplatePlanCodeLengthRule rule = new TemplatePlanCodeLengthRule(3600);
        TemplatePlan item = TemplatePlans.newTemplatePlan("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
