package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTemplateEstimateSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        DefaultTemplateEstimateSequenceRangeRule rule = new DefaultTemplateEstimateSequenceRangeRule(32, 255);
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
