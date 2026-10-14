package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RenewalThresholdRequiredCodeRule rule = new RenewalThresholdRequiredCodeRule("renewal threshold needs this field");
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
