package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CreditLineTemplateNameLengthRule rule = new CreditLineTemplateNameLengthRule(3600);
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
