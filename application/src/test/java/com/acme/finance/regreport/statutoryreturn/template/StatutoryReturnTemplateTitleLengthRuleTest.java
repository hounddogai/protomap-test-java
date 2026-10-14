package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnTemplateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StatutoryReturnTemplateTitleLengthRule rule = new StatutoryReturnTemplateTitleLengthRule(120);
        StatutoryReturnTemplate item = StatutoryReturnTemplates.newStatutoryReturnTemplate("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
