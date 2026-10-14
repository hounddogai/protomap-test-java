package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateBatchRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        TemplateBatchRequiredUnitRule rule = new TemplateBatchRequiredUnitRule("template batch needs an entry");
        TemplateBatch item = TemplateBatches.newTemplateBatch("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
