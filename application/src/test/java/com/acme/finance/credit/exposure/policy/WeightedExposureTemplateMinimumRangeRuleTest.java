package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedExposureTemplateMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        WeightedExposureTemplateMinimumRangeRule rule = new WeightedExposureTemplateMinimumRangeRule(9.9, 2146.7);
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("x", "y");
        item.setMinimum(2148.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
