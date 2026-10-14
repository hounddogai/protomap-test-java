package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateThresholdMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        TemplateThresholdMarginRangeRule rule = new TemplateThresholdMarginRangeRule(3.7, 2462.6);
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("x", "y");
        item.setMargin(2464.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
