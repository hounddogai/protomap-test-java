package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardTemplateCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ManualPurchaseCardTemplateCurrencyLengthRule rule = new ManualPurchaseCardTemplateCurrencyLengthRule(1000);
        ManualPurchaseCardTemplate item = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
