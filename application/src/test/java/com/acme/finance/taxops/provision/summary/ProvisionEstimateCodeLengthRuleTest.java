package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionEstimateCodeLengthRule rule = new ProvisionEstimateCodeLengthRule(32);
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
