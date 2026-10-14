package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineTemplateRequiredCodeRule rule = new CreditLineTemplateRequiredCodeRule("credit line template needs this field");
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
