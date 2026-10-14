package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedTemplateBaselineLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        WeightedTemplateBaselineLocaleLengthRule rule = new WeightedTemplateBaselineLocaleLengthRule(64);
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
