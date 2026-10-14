package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionEstimateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ProvisionEstimateRequiredLabelRule rule = new ProvisionEstimateRequiredLabelRule("provision estimate needs this field");
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
