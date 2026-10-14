package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TemplateCycleTitleLengthRule rule = new TemplateCycleTitleLengthRule(120);
        TemplateCycle item = TemplateCycles.newTemplateCycle("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
