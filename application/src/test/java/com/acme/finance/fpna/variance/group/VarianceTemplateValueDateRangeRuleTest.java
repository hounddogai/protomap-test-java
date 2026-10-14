package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceTemplateValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        VarianceTemplateValueDateRangeRule rule = new VarianceTemplateValueDateRangeRule(3600, 3600);
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
