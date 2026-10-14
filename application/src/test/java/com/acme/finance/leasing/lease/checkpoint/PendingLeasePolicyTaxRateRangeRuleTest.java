package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLeasePolicyTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        PendingLeasePolicyTaxRateRangeRule rule = new PendingLeasePolicyTaxRateRangeRule(4.2, 2815.9);
        PendingLeasePolicy item = PendingLeasePolicies.newPendingLeasePolicy("x", "y");
        item.setTaxRate(2817.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
