package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTemplateRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CreditLineTemplateRequiredNameRule rule = new CreditLineTemplateRequiredNameRule("credit line template needs an entry");
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
