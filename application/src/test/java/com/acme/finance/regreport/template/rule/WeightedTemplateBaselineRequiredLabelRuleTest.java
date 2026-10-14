package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedTemplateBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedTemplateBaselineRequiredLabelRule rule = new WeightedTemplateBaselineRequiredLabelRule("weighted template baseline needs an entry");
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
