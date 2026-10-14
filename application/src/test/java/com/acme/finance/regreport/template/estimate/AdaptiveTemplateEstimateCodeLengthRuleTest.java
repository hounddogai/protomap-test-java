package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveTemplateEstimateCodeLengthRule rule = new AdaptiveTemplateEstimateCodeLengthRule(80);
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
