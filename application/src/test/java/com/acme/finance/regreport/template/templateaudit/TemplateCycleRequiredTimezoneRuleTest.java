package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateCycleRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        TemplateCycleRequiredTimezoneRule rule = new TemplateCycleRequiredTimezoneRule("template cycle needs this field");
        TemplateCycle item = TemplateCycles.newTemplateCycle("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
