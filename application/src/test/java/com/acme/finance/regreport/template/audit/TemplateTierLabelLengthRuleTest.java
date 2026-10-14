package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateTierLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TemplateTierLabelLengthRule rule = new TemplateTierLabelLengthRule(86400);
        TemplateTier item = TemplateTiers.newTemplateTier("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
