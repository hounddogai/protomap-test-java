package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateMappingRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        TemplateMappingRequiredUnitRule rule = new TemplateMappingRequiredUnitRule("template mapping needs an entry");
        TemplateMapping item = TemplateMappings.newTemplateMapping("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
