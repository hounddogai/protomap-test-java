package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardTemplateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualPurchaseCardTemplateRequiredLabelRule rule = new ManualPurchaseCardTemplateRequiredLabelRule("manual purchase card template needs an entry");
        ManualPurchaseCardTemplate item = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
