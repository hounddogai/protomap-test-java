package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionEstimateEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ProvisionEstimateEndsAtRangeRule rule = new ProvisionEstimateEndsAtRangeRule(16, 80);
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
