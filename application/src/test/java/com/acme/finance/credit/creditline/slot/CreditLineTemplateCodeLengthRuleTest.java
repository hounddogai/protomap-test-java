package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTemplateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineTemplateCodeLengthRule rule = new CreditLineTemplateCodeLengthRule(64);
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
