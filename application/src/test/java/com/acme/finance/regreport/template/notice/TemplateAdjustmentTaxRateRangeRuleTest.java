package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAdjustmentTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        TemplateAdjustmentTaxRateRangeRule rule = new TemplateAdjustmentTaxRateRangeRule(6.4, 3505.1);
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("x", "y");
        item.setTaxRate(3506.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
