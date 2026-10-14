package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardMetricSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PurchaseCardMetricSequenceRangeRule rule = new PurchaseCardMetricSequenceRangeRule(32, 3600);
        PurchaseCardMetric item = PurchaseCardMetrics.newPurchaseCardMetric("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
