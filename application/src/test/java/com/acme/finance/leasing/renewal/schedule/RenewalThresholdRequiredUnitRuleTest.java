package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalThresholdRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        RenewalThresholdRequiredUnitRule rule = new RenewalThresholdRequiredUnitRule("renewal threshold needs a value");
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
