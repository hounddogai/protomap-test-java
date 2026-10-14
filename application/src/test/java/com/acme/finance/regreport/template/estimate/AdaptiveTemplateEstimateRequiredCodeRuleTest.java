package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveTemplateEstimateRequiredCodeRule rule = new AdaptiveTemplateEstimateRequiredCodeRule("adaptive template estimate needs this field");
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
