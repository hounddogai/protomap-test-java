package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        AdaptiveTemplateEstimateInterestRateRangeRule rule = new AdaptiveTemplateEstimateInterestRateRangeRule(6.9, 3432.6);
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("x", "y");
        item.setInterestRate(3434.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
