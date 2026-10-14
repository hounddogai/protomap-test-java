package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseEstimateRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LeaseEstimateRequiredLabelRule rule = new LeaseEstimateRequiredLabelRule("lease estimate needs this field");
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
