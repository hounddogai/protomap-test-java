package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateBatchRequiredCodeRule rule = new TemplateBatchRequiredCodeRule("template batch needs a value");
        TemplateBatch item = TemplateBatches.newTemplateBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
