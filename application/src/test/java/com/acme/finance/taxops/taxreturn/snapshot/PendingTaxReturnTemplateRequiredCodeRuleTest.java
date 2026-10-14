package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxReturnTemplateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingTaxReturnTemplateRequiredCodeRule rule = new PendingTaxReturnTemplateRequiredCodeRule("pending tax return template needs this field");
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
