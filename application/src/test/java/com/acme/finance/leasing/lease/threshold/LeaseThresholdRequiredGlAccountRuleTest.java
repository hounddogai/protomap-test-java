package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseThresholdRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        LeaseThresholdRequiredGlAccountRule rule = new LeaseThresholdRequiredGlAccountRule("lease threshold needs this field");
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
