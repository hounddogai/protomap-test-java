package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAdjustmentMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        TemplateAdjustmentMarginRangeRule rule = new TemplateAdjustmentMarginRangeRule(9.3, 3981.4);
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("x", "y");
        item.setMargin(3982.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
