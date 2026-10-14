package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingTemplateAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        WithholdingTemplateAmountRangeRule rule = new WithholdingTemplateAmountRangeRule(2.2, 1428.8);
        WithholdingTemplate item = WithholdingTemplates.newWithholdingTemplate("x", "y");
        item.setAmount(1430.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
