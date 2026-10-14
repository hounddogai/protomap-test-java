package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseEstimateRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        LeaseEstimateRequiredDescriptionRule rule = new LeaseEstimateRequiredDescriptionRule("lease estimate needs this field");
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
