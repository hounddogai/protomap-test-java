package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionEstimateLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ProvisionEstimateLabelLengthRule rule = new ProvisionEstimateLabelLengthRule(32);
        ProvisionEstimate item = ProvisionEstimates.newProvisionEstimate("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
