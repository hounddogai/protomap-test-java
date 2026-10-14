package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateTierCodeLengthRule rule = new TemplateTierCodeLengthRule(1000);
        TemplateTier item = TemplateTiers.newTemplateTier("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
