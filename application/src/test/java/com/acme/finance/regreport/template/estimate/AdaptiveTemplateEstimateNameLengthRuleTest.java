package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AdaptiveTemplateEstimateNameLengthRule rule = new AdaptiveTemplateEstimateNameLengthRule(16);
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
