package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateBatchCodeLengthRule rule = new TemplateBatchCodeLengthRule(32);
        TemplateBatch item = TemplateBatches.newTemplateBatch("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
