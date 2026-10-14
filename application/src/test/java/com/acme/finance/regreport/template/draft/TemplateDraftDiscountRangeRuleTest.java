package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateDraftDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        TemplateDraftDiscountRangeRule rule = new TemplateDraftDiscountRangeRule(7.5, 846.0);
        TemplateDraft item = TemplateDrafts.newTemplateDraft("x", "y");
        item.setDiscount(847.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
