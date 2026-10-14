package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardMetricRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PurchaseCardMetricRequiredLabelRule rule = new PurchaseCardMetricRequiredLabelRule("purchase card metric needs an entry");
        PurchaseCardMetric item = PurchaseCardMetrics.newPurchaseCardMetric("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
