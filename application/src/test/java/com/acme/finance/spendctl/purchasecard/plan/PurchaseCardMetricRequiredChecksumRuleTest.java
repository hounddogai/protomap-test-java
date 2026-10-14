package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardMetricRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PurchaseCardMetricRequiredChecksumRule rule = new PurchaseCardMetricRequiredChecksumRule("purchase card metric needs this field");
        PurchaseCardMetric item = PurchaseCardMetrics.newPurchaseCardMetric("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
