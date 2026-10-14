package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxReturnTemplateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingTaxReturnTemplateTitleLengthRule rule = new PendingTaxReturnTemplateTitleLengthRule(32);
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
