package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceTemplateFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        VarianceTemplateFxRateRangeRule rule = new VarianceTemplateFxRateRangeRule(2.5, 1429.9);
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("x", "y");
        item.setFxRate(1431.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
