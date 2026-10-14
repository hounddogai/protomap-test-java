package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateCycleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateCycleRequiredTitleRule rule = new TemplateCycleRequiredTitleRule("template cycle needs this field");
        TemplateCycle item = TemplateCycles.newTemplateCycle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
