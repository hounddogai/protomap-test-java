package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingEstimateRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RegionalBillingEstimateRevisionRangeRule rule = new RegionalBillingEstimateRevisionRangeRule(16, 255);
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
