package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnTemplateThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        StatutoryReturnTemplateThresholdRangeRule rule = new StatutoryReturnTemplateThresholdRangeRule(9.2, 284.6);
        StatutoryReturnTemplate item = StatutoryReturnTemplates.newStatutoryReturnTemplate("x", "y");
        item.setThreshold(286.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
