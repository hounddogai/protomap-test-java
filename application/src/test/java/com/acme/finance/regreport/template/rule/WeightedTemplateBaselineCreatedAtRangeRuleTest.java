package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedTemplateBaselineCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        WeightedTemplateBaselineCreatedAtRangeRule rule = new WeightedTemplateBaselineCreatedAtRangeRule(80, 120);
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("x", "y");
        item.setCreatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
