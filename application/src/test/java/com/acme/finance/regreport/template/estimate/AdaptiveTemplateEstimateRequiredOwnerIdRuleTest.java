package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        AdaptiveTemplateEstimateRequiredOwnerIdRule rule = new AdaptiveTemplateEstimateRequiredOwnerIdRule("adaptive template estimate needs a value");
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
