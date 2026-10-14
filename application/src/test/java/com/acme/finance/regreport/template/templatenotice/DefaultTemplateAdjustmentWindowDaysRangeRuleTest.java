package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateAdjustmentWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        DefaultTemplateAdjustmentWindowDaysRangeRule rule = new DefaultTemplateAdjustmentWindowDaysRangeRule(80, 255);
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
