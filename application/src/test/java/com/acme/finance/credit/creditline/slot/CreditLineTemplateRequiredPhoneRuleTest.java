package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTemplateRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        CreditLineTemplateRequiredPhoneRule rule = new CreditLineTemplateRequiredPhoneRule("credit line template needs an entry");
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
