package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallTemplateRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        CapitalCallTemplateRequiredExternalRefRule rule = new CapitalCallTemplateRequiredExternalRefRule("capital call template needs a value");
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
