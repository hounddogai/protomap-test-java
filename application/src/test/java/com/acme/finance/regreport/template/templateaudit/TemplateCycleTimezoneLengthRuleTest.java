package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateCycleTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        TemplateCycleTimezoneLengthRule rule = new TemplateCycleTimezoneLengthRule(3600);
        TemplateCycle item = TemplateCycles.newTemplateCycle("x", "y");
        item.setTimezone("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
