package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionEstimateRequiredCodeRule rule = new ProvisionEstimateRequiredCodeRule("provision estimate needs this field");
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
