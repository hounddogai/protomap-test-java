package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VarianceBaselineRequiredLabelRule rule = new VarianceBaselineRequiredLabelRule("variance baseline needs an entry");
        VarianceBaseline item = VarianceBaselines.newVarianceBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
