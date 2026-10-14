package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPurchaseCardMetricCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        GlobalPurchaseCardMetricCountryLengthRule rule = new GlobalPurchaseCardMetricCountryLengthRule(64);
        GlobalPurchaseCardMetric item = GlobalPurchaseCardMetrics.newGlobalPurchaseCardMetric("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
